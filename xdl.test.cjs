const { test } = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const vm = require('node:vm');

async function form(profile) {
    const controls = {};
    for (const id of ['language', 'type', 'gradle', 'di-type', 'room-database',
        'android-kotlin-multiplatform-library', 'develocity', 'develocity-url', 'type-of-string-resources', 'xdl-help']) {
        controls[id] = {
            value: '', checked: false, disabled: false, hidden: false, field: {}, listeners: [], options: [],
            add(option) { this.options.push(option); },
            replaceChildren(...options) { this.options = options; this.value = options[0]?.value; },
            setAttribute() {},
            addEventListener(event, listener) { this.listeners.push(listener); },
            closest() { return this.field; },
            querySelector() { return controls.androidOption; },
            change(value) { this.value = value; this.listeners.forEach(listener => listener()); }
        };
    }
    controls.androidOption = { disabled: false };
    controls.language.value = 'kts';
    controls.type.value = 'android';
    controls['di-type'].value = 'hilt';
    controls.gradle.value = 'gradle_9_9_4';
    controls.gradle.options = [{ value: 'gradle_9_9_4' }, { value: 'gradle_8_13' }];
    const html = fs.readFileSync(__dirname + '/index.html', 'utf8');
    const source = html.slice(html.indexOf('async function enableXdl()'), html.indexOf('function updateShapeDiagram()'));
    const context = vm.createContext({
        document: { getElementById: id => controls[id] },
        fetch: async () => ({ ok: true, json: async () => profile }), api: '/api',
        Option: function(text, value) { this.text = text; this.value = value; }
    });
    await vm.runInContext(source + '\nenableXdl()', context);
    return controls;
}

test('Android XDL preserves project type and restricts only incompatible options', async () => {
    const c = await form({ xdlGradle: '9.10.0-milestone-2', xdlAndroid: true });
    c.language.change('xdl');
    assert.equal(c.type.value, 'android');
    assert.equal(c.androidOption.disabled, false);
    assert.equal(c.gradle.value, '9.10.0-milestone-2');
    assert.equal(c['di-type'].disabled, false);
    assert.equal(c['room-database'].disabled, false);
    assert.equal(c['android-kotlin-multiplatform-library'].disabled, true);
    assert.match(c['xdl-help'].textContent, /Hilt uses JDK 23/);
    c['di-type'].change('none');
    assert.equal(c['android-kotlin-multiplatform-library'].disabled, false);
    c['android-kotlin-multiplatform-library'].checked = true;
    c['android-kotlin-multiplatform-library'].change('');
    assert.equal(c['room-database'].disabled, true);
    c['di-type'].change('metro');
    assert.equal(c['android-kotlin-multiplatform-library'].checked, false);
    assert.equal(c['room-database'].disabled, true);
    c.type.change('jvm');
    assert.equal(c['di-type'].value, 'none');
    assert.equal(c['di-type'].disabled, true);
    c.type.change('android');
    assert.equal(c['di-type'].value, 'metro');
    c.language.change('kts');
    assert.equal(c.gradle.value, 'gradle_9_9_4');
    assert.equal(c['di-type'].value, 'hilt');
    assert.equal(c['develocity'].disabled, false);
    assert.equal(c['room-database'].disabled, false);
});

test('older backends retain JVM-only XDL and restore original controls', async () => {
    const c = await form({ xdlGradle: '9.10.0-milestone-2' });
    c.language.change('xdl');
    assert.equal(c.type.value, 'jvm');
    assert.equal(c.androidOption.disabled, true);
    assert.equal(c['di-type'].value, 'none');
    c.language.change('kts');
    assert.equal(c.type.value, 'android');
    assert.equal(c['di-type'].value, 'hilt');
    assert.equal(c.androidOption.disabled, false);
});

test('unavailable XDL never adds the language option', async () => {
    const c = await form({ xdlGradle: null, xdlAndroid: false });
    assert.equal(c.language.options.length, 0);
});
