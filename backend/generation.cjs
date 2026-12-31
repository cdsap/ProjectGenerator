const fs = require('node:fs/promises');
const path = require('node:path');
const { promisify, stripVTControlCharacters } = require('node:util');
const execFile = promisify(require('node:child_process').execFile);

class InvalidRequest extends Error {}

function argumentsFor(body, xdlGradle, xdlAndroid = false) {
    const enabled = key => [true, 'true', '1', 1].includes(body[key]);
    function choice(name, value, options) {
        if (!options.includes(value)) throw new InvalidRequest('Invalid ' + name + '. Choose ' + options.join(', ') + '.');
        return value;
    }
    const modules = Number(body.modules);
    const layers = Number(body.layers ?? 5);
    if (!Number.isInteger(modules) || modules < 2 || modules > 300) {
        throw new InvalidRequest('Choose between 2 and 300 modules.');
    }
    if (!Number.isInteger(layers) || layers < 1 || layers >= modules) {
        throw new InvalidRequest('Choose at least one layer and fewer layers than modules.');
    }
    const language = choice('language', body.language ?? 'kts', ['kts', 'groovy', 'both', 'xdl']);
    const type = choice('type', body.type ?? 'android', ['jvm', 'android']);
    const di = choice('di', String(body.di ?? body['di-type'] ?? (language === 'xdl' ? 'none' : 'hilt')).toLowerCase(),
        ['hilt', 'metro', 'none']);
    const room = enabled('room-database') || enabled('roomDatabase');
    const kmp = enabled('android-kotlin-multiplatform-library') || enabled('androidKotlinMultiplatformLibrary');
    if (language === 'xdl') {
        if (!xdlGradle) throw new InvalidRequest('XDL is unavailable on this server.');
        if (type === 'android' && !xdlAndroid) throw new InvalidRequest('Android XDL is unavailable on this server.');
        if (type === 'jvm' && (di !== 'none' || room || kmp || body.processor)) {
            throw new InvalidRequest('JVM XDL requires no DI or Android options.');
        }
        if (type === 'android' && (body.processor || (kmp && (di !== 'none' || room)) || (room && di === 'metro'))) {
            throw new InvalidRequest('Android XDL requires KSP2, KMP without DI or Room, and Room with none or Hilt DI.');
        }
        if (enabled('develocity') || body['develocity-url']) {
            throw new InvalidRequest('Disable Develocity for the hosted XDL profile.');
        }
        if (body.gradle && body.gradle !== xdlGradle) throw new InvalidRequest('XDL requires Gradle ' + xdlGradle + '.');
    }
    const count = Number.parseInt(body['classes-module'], 10);
    const args = ['generate-project', '--modules=' + modules, '--layers=' + layers, '--language=' + language,
        '--type=' + type, '--di=' + di, '--classes-module=' + (Number.isNaN(count) ? 15 : Math.max(10, Math.min(count, 15))),
        '--shape=' + choice('shape', body.shape ?? 'rectangle',
            ['rectangle', 'flat', 'rhombus', 'triangle', 'inverse_triangle', 'middle_bottleneck']),
        '--classes-module-type=' + choice('class distribution', body['classes-module-type'] ?? 'fixed', ['fixed', 'random']),
        '--type-of-string-resources=' + choice('string resources', body['type-of-string-resources'] ?? 'normal', ['normal', 'large'])];
    const name = body['project-name'];
    if (name && (typeof name !== 'string' || !/^[\p{L}\p{N}_][\p{L}\p{N}_. -]*$/u.test(name))) {
        throw new InvalidRequest('Use letters, digits, spaces, dots, underscores or hyphens in project-name.');
    }
    for (const option of ['project-name', 'gradle', 'develocity-url']) {
        if (body[option]) args.push('--' + option + '=' + body[option]);
    }
    if (enabled('generate-unit-test') || enabled('generateUnitTest')) args.push('--generate-unit-test');
    if (enabled('develocity')) args.push('--develocity');
    if (body.processor && type === 'android') {
        throw new InvalidRequest('Configure the Kotlin processor in the versions YAML.');
    }
    if (room) args.push('--room-database');
    if (kmp) args.push('--android-kotlin-multiplatform-library');
    return args;
}

async function inWorkspace(tempRoot, action) {
    const dir = await fs.mkdtemp(path.join(tempRoot, 'pg-'));
    try {
        return await action(dir);
    } finally {
        await fs.rm(dir, { recursive: true, force: true });
    }
}

function androidXdlVersions(di) {
    return JSON.stringify({
        project: { jdk: di === 'hilt' ? '23' : '21' },
        additionalSettingsPlugins: [],
        additionalBuildGradleRootPlugins: []
    });
}

async function detectAndroidXdl(cli, tempRoot) {
    const profiles = [
        ['none', []], ['metro', []], ['hilt', []],
        ['none', ['--room-database']], ['hilt', ['--room-database']],
        ['none', ['--android-kotlin-multiplatform-library']]
    ];
    for (const [di, flags] of profiles) {
        await inWorkspace(tempRoot, async cwd => {
            await fs.writeFile(path.join(cwd, 'versions.yaml'), androidXdlVersions(di));
            await execFile(cli, ['generate-project', '--modules=6', '--layers=3', '--type=android',
                '--language=xdl', '--di=' + di, '--versions-file=versions.yaml', '--output-dir=probe', ...flags],
                { cwd, timeout: 30000 });
            await fs.access(path.join(cwd, 'probe/settings.gradle.xdl'));
        });
    }
    return true;
}

async function detectXdl(cli, tempRoot) {
    // Older releases can accept --language xdl for validation without emitting a build.
    return inWorkspace(tempRoot, async cwd => {
        await execFile(cli, ['generate-project', '--modules=6', '--type=jvm', '--language=xdl', '--output-dir=probe'],
            { cwd, timeout: 30000 });
        await fs.access(path.join(cwd, 'probe/settings.gradle.xdl'));
        const wrapper = await fs.readFile(path.join(cwd, 'probe/gradle/wrapper/gradle-wrapper.properties'), 'utf8');
        return wrapper.match(/\/gradle-([\w.-]+)-bin\.zip/)?.[1] ?? null;
    });
}

async function generate(cli, cwd, args, upload) {
    if (!upload && args.includes('--language=xdl') && args.includes('--type=android')) {
        const di = args.find(arg => arg.startsWith('--di='))?.slice(5) ?? 'none';
        upload = { buffer: androidXdlVersions(di) };
    }
    if (upload) {
        await fs.writeFile(path.join(cwd, 'versions.yaml'), upload.buffer);
        args.push('--versions-file=' + path.join(cwd, 'versions.yaml'));
    }
    const project = path.join(cwd, 'project');
    await fs.mkdir(project);
    const xdl = args.includes('--language=xdl');
    if (xdl) args.push('--output-dir=' + project);
    try {
        await execFile(cli, args, { cwd: project, timeout: 120000, env: { ...process.env, NO_COLOR: '1' } });
    } catch (error) {
        if (error.killed || typeof error.code !== 'number') throw error;
        const output = stripVTControlCharacters(`${error.stderr ?? ''}\n${error.stdout ?? ''}`);
        const message = output.match(/^\s*Error:\s+(.+)$/m)?.[1];
        if (message) throw new InvalidRequest(message);
        if (upload && error.stderr?.includes('jackson')) throw new InvalidRequest('Check the uploaded versions YAML.');
        throw error;
    }
    const archive = path.join(cwd, 'project.zip');
    await execFile('zip', ['-qr', archive, '.'], { cwd: project, timeout: 120000 });
    return archive;
}

module.exports = { argumentsFor, detectXdl, detectAndroidXdl, inWorkspace, generate, InvalidRequest };
