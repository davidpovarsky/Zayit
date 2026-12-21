// Part of Zayit, under the repository LICENSE (AGPLv3 with required attribution).
// Powered by the technologies that drive Zayit — https://zayitapp.com/

import assert from 'node:assert/strict';
import fs from 'node:fs';
import path from 'node:path';
import { createHash } from 'node:crypto';
import { createRequire } from 'node:module';
import { spawnSync } from 'node:child_process';

const root = path.resolve(process.argv[2] || '.');
const require = createRequire(path.join(root, 'package.json'));
const esbuild = require('esbuild');
const hash = data => createHash('sha256').update(data).digest('hex');
const cache = path.join(root, 'node_modules', '.cache');
fs.mkdirSync(cache, { recursive: true });
const scratch = fs.mkdtempSync(path.join(cache, 'zayit-i18n-compat-'));
const cases = [
  { name: 'saved-he-browser-en', saved: 'he', browser: 'en-US', expected: 'he' },
  { name: 'saved-en-browser-he', saved: 'en', browser: 'he-IL', expected: 'en' },
  { name: 'browser-he', saved: null, browser: 'he-IL', expected: 'he' },
  { name: 'browser-en', saved: null, browser: 'en-US', expected: 'en' },
  { name: 'invalid-saved-browser-he', saved: 'fr', browser: 'he-IL', expected: 'he' },
  { name: 'unsupported-browser-fallback', saved: null, browser: 'fr-FR', expected: 'en' },
];
async function runCase() {
  const assert = (await import('node:assert/strict')).default;
  const fs = (await import('node:fs')).default;
  const fixture = JSON.parse(process.argv[2]);
  const root = process.argv[3];
  const memory = new Map(fixture.saved === null ? [] : [['language', fixture.saved]]);
  Object.defineProperty(globalThis, 'navigator', { value: { language: fixture.browser, languages: [fixture.browser] }, configurable: true });
  globalThis.localStorage = { getItem: key => memory.get(key) ?? null, setItem: (key, value) => memory.set(key, value) };
  globalThis.document = { documentElement: { dir: 'ltr', lang: 'en' } };
  let assertions = 0;
  function equal(actual, expected, label) { assertions++; assert.deepEqual(actual, expected, label); }
  function check(condition, label) { assertions++; assert.ok(condition, label); }
  const { i18n, LANGUAGE_STORAGE_KEY, Navigation } = await import('./consumer.mjs');
  if (!i18n.isInitialized) await new Promise(resolve => i18n.on('initialized', resolve));
  equal(LANGUAGE_STORAGE_KEY, 'language', 'original shared preference key');
  equal(i18n.language, fixture.expected, 'original startup selection');
  equal(document.documentElement.dir, fixture.expected === 'he' ? 'rtl' : 'ltr', 'original initial document direction');
  const React = await import('react');
  const { MemoryRouter } = await import('react-router-dom');
  const { renderToStaticMarkup } = await import('react-dom/server');
  function leaves(value, prefix = '') {
    return Object.entries(value).flatMap(([key, child]) => {
      const name = prefix ? prefix + '.' + key : key;
      return typeof child === 'string' ? [[name, child]] : leaves(child, name);
    });
  }
  function escapeHTML(value) {
    return value.replaceAll('&', '&amp;').replaceAll('<', '&lt;').replaceAll('>', '&gt;').replaceAll('"', '&quot;').replaceAll("'", '&#x27;');
  }
  for (const language of ['en', 'he']) {
    const messages = JSON.parse(fs.readFileSync(root + '/src/i18n/' + language + '.json', 'utf8'));
    equal(i18n.getResourceBundle(language, 'translation'), messages, 'complete original resource bundle');
    await i18n.changeLanguage(language);
    equal(i18n.language, language, 'language change completion');
    equal(i18n.dir(), language === 'he' ? 'rtl' : 'ltr', 'library direction');
    for (const [key, value] of leaves(messages)) {
      equal(i18n.t(key, { status: 503 }), value.replaceAll('{{status}}', '503'), language + ':' + key);
    }
    const markup = renderToStaticMarkup(React.createElement(MemoryRouter, null, React.createElement(Navigation)));
    check(markup.includes(escapeHTML(messages.nav.features)), 'original Navigation translated features');
    check(markup.includes(escapeHTML(messages.nav.download)), 'original Navigation translated download');
    check(markup.includes(language === 'he' ? 'זית' : 'Zayit'), 'original Navigation language logo');
    check(markup.includes('href="/download"'), 'original Navigation router link');
  }
  await i18n.changeLanguage('fr');
  const english = JSON.parse(fs.readFileSync(root + '/src/i18n/en.json', 'utf8'));
  equal(i18n.t('nav.features'), english.nav.features, 'configured English fallback');
  console.log(JSON.stringify({ case: fixture.name, status: 'PASS', assertions }));
}
try {
  const result = esbuild.buildSync({
    absWorkingDir: root,
    stdin: {
      contents: 'export { default as i18n, LANGUAGE_STORAGE_KEY } from "./src/i18n/index.ts"; export { Navigation } from "./src/components/Navigation.tsx";',
      resolveDir: root, sourcefile: 'original-consumer-entry.ts', loader: 'ts',
    },
    bundle: true, packages: 'external', platform: 'node', format: 'esm',
    jsx: 'automatic', write: false, metafile: true, logLevel: 'silent',
  });
  fs.writeFileSync(path.join(scratch, 'consumer.mjs'), result.outputFiles[0].contents);
  fs.writeFileSync(path.join(scratch, 'case.mjs'), '(' + runCase.toString() + ')().catch(error => { console.error(error); process.exitCode = 1; });');
  const outcomes = [];
  for (const fixture of cases) {
    const child = spawnSync(process.execPath, [path.join(scratch, 'case.mjs'), JSON.stringify(fixture), root], {
      encoding: 'utf8', timeout: 10000, maxBuffer: 1024 * 1024,
    });
    if (child.status !== 0) throw new Error(fixture.name + ': ' + JSON.stringify({ status: child.status, signal: child.signal, error: child.error?.message, stdout: child.stdout, stderr: child.stderr }));
    const line = child.stdout.trim().split('\n').findLast(line => line.startsWith('{"case":'));
    assert.ok(line, 'missing terminal child result');
    outcomes.push(JSON.parse(line));
  }
  const source = Object.keys(result.metafile.inputs).filter(name => name !== 'original-consumer-entry.ts').map(name => ({
    path: name, sha256: hash(fs.readFileSync(path.resolve(root, name))),
  }));
  const version = name => JSON.parse(fs.readFileSync(path.join(root, 'node_modules', name, 'package.json'), 'utf8')).version;
  console.log(JSON.stringify({
    status: 'PASS', cases: outcomes.length, assertions: outcomes.reduce((sum, row) => sum + row.assertions, 0),
    outcomes, source, lock_sha256: hash(fs.readFileSync(path.join(root, 'package-lock.json'))),
    versions: { i18next: version('i18next'), react_i18next: version('react-i18next'), react: version('react') },
    scope: 'Whole original startup module, all 153 translations in each language, interpolation, fallback, and original Navigation through actual React SSR. Controlled browser globals; no mounted browser interaction, live network, or exploit reproduction.',
  }));
} finally {
  fs.rmSync(scratch, { recursive: true, force: true });
}
