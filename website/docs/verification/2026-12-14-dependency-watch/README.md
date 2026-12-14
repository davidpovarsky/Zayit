# Website dependency remediation — 14 December 2026

## Product change

The recovered Dependency Watch alerts reference the website in `davidpovarsky/Zayit`, originally at `b9510271834e03eccb167d5712a24ac9efe2af8a`. The same affected dependency lines were confirmed at the current source `c3bcbc521bfdafce36a5dd8bda51e876d5e7ba76`.

The lockfile now resolves the supported fixes within the original direct dependency ranges. This includes source-map-js 1.3.0, js-yaml 4.3.3, picomatch 4.0.7, minimatch 3.1.5, and typescript-eslint 8.76.0 with its own declared minimatch 11.0.13 dependency. No override or `--force` was used. The only direct manifest change is i18next `^25.7.4` to `^26.7.2`.

The i18next major change was reviewed against the official 25-to-26 migration guide. The original website uses none of the removed formatter, initImmediate, or support-notice APIs. The original react-i18next 16.5.3 and TypeScript 5.9.3 satisfy the published peers. All original application code, Hebrew/English resources, runtime settings, deployment workflows, and license files remain unchanged. Current resolved package license metadata, including the build-tool BlueOak-1.0.0 dependencies, remains in the lockfile.

## Actual verification

Actual runtime: Linux, Node 24.22.0, npm 11.19.1, 14 December 2026. These are scoped development results, not a GitHub Pages deployment or a claim that the existing Node 20 CI has run.

| Check | Actual result |
| --- | --- |
| Frozen install, lifecycle scripts disabled | PASS |
| npm audit, complete final lock | 20 baseline findings to 0 at the time of the scan |
| Original TypeScript + Vite production build | PASS |
| Original i18n startup and Navigation compatibility | 6 cases / 1,944 assertions PASS on both original and candidate locks |
| All original translation strings | 153 English + 153 Hebrew strings, interpolation and fallback checked in every startup case |
| Original Navigation consumer | Rendered through actual React SSR and original router dependencies |
| ESLint | 10 errors in baseline and candidate, exactly equal after replacing the different absolute worktree prefixes |
| Source preservation | Same four complete consumer/resource hashes in both compatibility runs |

The compatibility test is `../../../scripts/verify-i18n-compatibility.mjs` relative to this directory. From `website`, run:

```sh
node scripts/verify-i18n-compatibility.mjs .
```

The test compiles the whole original i18n startup module and Navigation component, with their original resources, using the installed esbuild. It runs six fresh processes with controlled browser globals. It checks saved-language selection, browser-language fallback, the shared preference key, initial document direction, actual library language changes, every translation, interpolation, English fallback, and the actual Navigation output. It is not a mounted browser interaction test, and does not call live services.

The existing lint errors are seven render-purity diagnostics for Math.random in App.tsx, two Fast Refresh diagnostics, and one prefer-const diagnostic. No lint rule was weakened. The candidate build also reports a 505.43 kB minified JavaScript chunk; this is a warning, not a failed build.

## Preserved attempts and evidence

The initial five-package update and its minimized lock are preserved. The first validation setup stopped before npm execution because GNU time was absent. Validation was then performed with the already installed GNU timeout and Python elapsed-time capture. An initial 45-second metadata-resolution attempt returned no JSON; its original exit was not captured and is not invented. The bounded second compatible update completed, leaving one i18next advisory. The reviewed i18next 26 migration removed that remaining finding.

`I18NEXT-VALIDATION.json`, `BASELINE-VALIDATION.json`, and `COMPARISON.json` record the actual runs, raw-output hashes, and comparison. `FINAL-LOCK-DELTA.json` records dependency/version/license/engine changes. All raw outputs and intermediate lock snapshots are retained. The intermediate human-readable lint output is stored byte-exact in lint.stdout.log.gz so its original trailing blank line is preserved without modifying the source whitespace gate.

Independent source review: Noam, agent-f9f5e97be4914298805813b89af55a4b, under conversation conv-7f1757a35c5a4a8eb58c62eff20d30ae. Review found the original consumers, dependency peers, declared parent-to-minimatch relationship, registry origins, and test scope consistent. This review did not rerun tests.

## Handoff

Development branch: `fix/ariel-v5-website-dependencies-20261214`. Use a reviewable PR to the existing product branch. A push to master publishes GitHub Pages, so master was not changed by this work. The shared Dependency Watch tasks remain open for other repositories.

Primary references:

- https://www.i18next.com/misc/migration-guide#v25.x.x-to-v26.0.0
- https://github.com/i18next/i18next/security/advisories/GHSA-6jcc-5g8w-32mx
- https://github.com/advisories/GHSA-68fv-2mgg-jv7q
- https://github.com/advisories/GHSA-2883-xcg3-v3hh

## License and attribution

These verification additions follow the original repository LICENSE and contribution terms. Powered by the technologies that drive Zayit — https://zayitapp.com/.

The original contribution was preserved at branch preserve/ariel-v5-website-95e94db8 before adding the missing DCO sign-off. The signed replacement has the identical tree. This follow-up adds attribution comments and documentation only; the complete executed checker body and all product inputs remain byte-exact. No new test execution is claimed for this metadata/documentation correction.
