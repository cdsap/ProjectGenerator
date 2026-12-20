const { test } = require('node:test');
const { setTimeout: delay } = require('node:timers/promises');
const assert = require('node:assert/strict');
const fs = require('node:fs/promises');
const path = require('node:path');
const os = require('node:os');
const { promisify } = require('node:util');
const execFile = promisify(require('node:child_process').execFile);
const { argumentsFor, detectXdl, inWorkspace, generate, InvalidRequest } = require('./generation.cjs');

const profile = '9.10.0-milestone-2';
const jvm = { type: 'jvm', language: 'xdl', modules: '10' };

test('keep the web limit, legacy names and single argument boundaries', () => {
    const args = argumentsFor({
        modules: 300, 'di-type': 'none', roomDatabase: true, generateUnitTest: '1',
        'project-name': 'Example project'
    });
    for (const flag of ['--modules=300', '--di=none', '--room-database', '--generate-unit-test', '--project-name=Example project']) {
        assert.ok(args.includes(flag));
    }
    assert.throws(() => argumentsFor({ modules: 301 }), /300/);
    assert.throws(() => argumentsFor({ modules: 10, layers: 10 }), /layers/);
    assert.throws(() => argumentsFor({ modules: 10, language: 'unknown' }), /language/);
    assert.throws(() => argumentsFor({ modules: 10, 'project-name': '../outside' }), /project-name/);
});

test('only accept the advertised XDL JVM profile', () => {
    assert.throws(() => argumentsFor(jvm), /unavailable/);
    for (const options of [{ type: 'android' }, { roomDatabase: true }, { androidKotlinMultiplatformLibrary: true },
        { develocity: true }, { gradle: '9.9.4' }, { di: 'metro' }]) {
        assert.throws(() => argumentsFor({ ...jvm, ...options }, profile), /XDL/);
    }
    assert.ok(argumentsFor({ ...jvm, gradle: profile }, profile).includes('--gradle=' + profile));
});

test('remove generated files even if the download fails', async t => {
    const root = await fs.mkdtemp(path.join(os.tmpdir(), 'pg-cleanup-'));
    t.after(() => fs.rm(root, { recursive: true, force: true }));
    await assert.rejects(inWorkspace(root, async dir => {
        await fs.writeFile(path.join(dir, 'out.zip'), 'example');
        throw new Error('download interrupted');
    }), /download interrupted/);
    assert.deepEqual(await fs.readdir(root), []);
});

test('CLI usage errors survive terminal formatting on either output stream', async () => {
    for (const stream of ['stdout', 'stderr']) {
        await inWorkspace(os.tmpdir(), async cwd => {
            const stub = path.join(cwd, 'cli');
            const message = 'Usage: generate-project\\n\\n\\033[31mError:\\033[0m --room-database requires Android\\n';
            await fs.writeFile(stub, `#!/bin/sh\nprintf '${message}' ${stream === 'stderr' ? '>&2' : ''}\nexit 1\n`, { mode: 0o755 });
            await assert.rejects(generate(stub, cwd, []), {
                constructor: InvalidRequest,
                message: '--room-database requires Android'
            });
        });
    }
});

const cli = process.env.TEST_GENERATOR_CLI;
test('downloaded XDL ZIP builds and uploaded configuration stays out of the archive', { skip: !cli }, async t => {
    const { createApp } = require('./server.cjs');
    const base = await fs.mkdtemp(path.join(os.tmpdir(), 'pg-web-test-'));
    t.after(() => fs.rm(base, { recursive: true, force: true }));
    const work = path.join(base, 'requests');
    await fs.mkdir(work);
    assert.equal(await detectXdl(cli, work), profile);
    const app = createApp({ cli, tempRoot: work, xdlGradle: profile, verify: async token => token === 'valid' });
    const server = app.listen(0, '127.0.0.1');
    t.after(() => server.close());
    await new Promise(resolve => server.once('listening', resolve));
    const api = 'http://127.0.0.1:' + server.address().port + '/api';
    assert.equal((await (await fetch(api + '/capabilities')).json()).xdlGradle, profile);
    async function request(token, yaml) {
        const body = new FormData();
        for (const [key, value] of Object.entries({ ...jvm, captchaToken: token, 'generate-unit-test': 'true' })) {
            body.set(key, value);
        }
        body.set('versions-file', new Blob([yaml]), 'versions.yaml');
        return fetch(api + '/generate', { method: 'POST', body });
    }
    assert.equal((await request('invalid', '{}')).status, 403);
    const invalid = await request('valid', 'android: {roomDatabase: true}');
    assert.equal(invalid.status, 400);
    assert.match(await invalid.text(), /room-database/);
    const res = await request('valid', 'project: {jdk: "23"}');
    assert.equal(res.status, 200);
    await fs.writeFile(path.join(base, 'out.zip'), Buffer.from(await res.arrayBuffer()));
    await execFile('unzip', ['-q', 'out.zip', '-d', 'project'], { cwd: base });
    // The client can receive the last byte before the server finishes removing the workspace.
    for (let attempt = 0; attempt < 100; attempt++) {
        if ((await fs.readdir(work)).length === 0) break;
        await delay(50);
    }
    assert.deepEqual(await fs.readdir(work), []);
    const cwd = path.join(base, 'project');
    await fs.access(path.join(cwd, 'settings.gradle.xdl'));
    assert.ok(!(await fs.readdir(cwd)).includes('versions.yaml'));
    await execFile('./gradlew', ['--no-scan', '--max-workers=2', 'assemble', 'test'], { cwd, maxBuffer: 8 * 1024 * 1024 });
    const files = await fs.readdir(path.join(cwd, 'app/app/build/test-results/test'));
    assert.ok(files.some(name => name.startsWith('TEST-') && name.endsWith('.xml')));
});
