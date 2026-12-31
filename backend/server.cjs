const express = require('express');
const multer = require('multer');
const cors = require('cors');
const os = require('node:os');
const { randomUUID } = require('node:crypto');
const { argumentsFor, detectXdl, detectAndroidXdl, generate, inWorkspace, InvalidRequest } = require('./generation.cjs');

async function verifyCaptcha(token) {
    const secret = process.env.RECAPTCHA_SECRET_KEY;
    if (!secret || !token || typeof token !== 'string') return false;
    const response = await fetch('https://www.google.com/recaptcha/api/siteverify', {
        method: 'POST',
        body: new URLSearchParams({ secret, response: token }),
        signal: AbortSignal.timeout(10000)
    });
    return response.ok && (await response.json()).success === true;
}

function createApp({ cli, tempRoot, xdlGradle, xdlAndroid = false, verify = verifyCaptcha }) {
    const app = express();
    const upload = multer({ storage: multer.memoryStorage(), limits: { fileSize: 1024 * 1024, files: 1, fields: 32 } });
    app.use(cors({
        origin: 'https://cdsap.github.io',
        methods: ['GET', 'POST', 'OPTIONS'],
        allowedHeaders: ['Content-Type', 'Authorization']
    }));
    app.use(express.urlencoded({ extended: true }));
    app.use(express.json());
    app.get('/', (req, res) => res.json({ status: 'OK', message: 'Project Generator Backend is running' }));
    app.get('/health', (req, res) => res.json({ status: 'OK', timestamp: new Date().toISOString() }));
    app.get('/api/capabilities', (req, res) => res.json({ xdlGradle, xdlAndroid }));
    app.post('/api/generate', upload.single('versions-file'), async (req, res) => {
        if (!await verify(req.body?.captchaToken)) return res.status(403).send('Invalid CAPTCHA');
        const args = argumentsFor(req.body, xdlGradle, xdlAndroid);
        await inWorkspace(tempRoot, async cwd => {
            const archive = await generate(cli, cwd, args, req.file);
            await new Promise((resolve, reject) => {
                res.download(archive, 'project-' + randomUUID() + '.zip', error => error ? reject(error) : resolve());
            });
        });
    });
    app.use((error, req, res, next) => {
        if (res.headersSent) return res.destroy();
        if (error instanceof InvalidRequest) return res.status(400).type('text').send(error.message);
        if (error instanceof multer.MulterError || error.status === 400) {
            return res.status(400).send('Check request fields and upload one YAML file up to 1 MiB.');
        }
        // Child-process errors may contain command arguments or uploaded values.
        console.error('Project generation failed', error.code ?? error.name);
        res.status(500).send('Generation failed.');
    });
    return app;
}

if (require.main === module) {
    const cli = '/usr/local/bin/projectGenerator';
    const tempRoot = os.tmpdir();
    detectXdl(cli, tempRoot).catch(() => null).then(async xdlGradle => {
        const xdlAndroid = xdlGradle ? await detectAndroidXdl(cli, tempRoot).catch(() => false) : false;
        const server = createApp({ cli, tempRoot, xdlGradle, xdlAndroid }).listen(process.env.PORT || 8080, '0.0.0.0');
        process.on('SIGTERM', () => server.close());
    });
}

module.exports = { createApp };
