# Website lint and render initialization

The ten original website lint errors are corrected without disabling or changing a rule.

- The existing 20-particle array now uses a lazy useState initializer. Its values and animation configuration are unchanged and remain stable for the mount.
- AppWithModal moves from the side-effect entry point into its own component module. Its complete function body and modal/router behavior are byte-exact.
- The unused useTheme export is removed from ThemeContext.tsx; a full website source search found no consumer. The provider body and separate hooks/useTheme.ts remain unchanged.
- updateLinkTag uses const for a binding that is never reassigned.

## Actual verification

On 2026-12-14 20:01:36–20:02:01 UTC, the original scripts passed:
- npm run lint -- --format json: 0 errors, 0 warnings; baseline had 10 errors.
- npm run build: TypeScript and Vite passed. The original bundle-size advisory above 500kB remains; no warning threshold was changed.
- The unchanged i18n compatibility program: six cases and 1,944 assertions passed on both Hebrew/English resource bundles and original Navigation through actual React SSR.

Package lock and ESLint configuration stayed byte-exact. No new dependency or unit-test mirror was added for this small boundary correction. No browser interaction, visual animation, complete desktop build or release claim follows from these website checks.

Source hashes, full native command output and Noam's independent source review are retained beside this file. Baseline dependency/lint evidence remains in ../2026-12-14-dependency-watch. All changes are based on 398c8445a3dec1b969cece94970ba2d09e09bb31.

Powered by the technologies that drive Zayit — https://zayitapp.com/
