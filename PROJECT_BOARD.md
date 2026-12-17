# Project Board

This is a living working-memory document for this repository.
It is intentionally lightweight. Humans and coding agents should update it when useful discoveries, ideas, plans, optimizations, problems, or follow-up work arise during normal development.
Do not turn this into a duplicate issue tracker or a dump of temporary thoughts.

## Inbox

Quick captures that still need classification.

## Ideas & Opportunities

Potential improvements, features, optimizations, or architectural ideas.

## Discoveries & Tips

- 2026-12-14: Windows native-image consumers must select the original Nucleus action's graalvm input so NIK and MSVC are prepared together. The default JBR branch in the pinned producer contains a malformed PATH entry. See docs/verification/2026-12-14-windows-toolchain.

- 2026-12-14: The Jewel0.37.0-262.4852.74/icons262.4852.74 catalog pair is not published in the original repositories. The official Jewel0.37.0-261.26222.65/icons261.26222.65 pair resolves all seven required POM/JAR identities without changing Kotlin or Compose. See docs/verification/2026-12-14-jewel-artifacts.

Useful technical discoveries, undocumented behavior, shortcuts, implementation tricks, platform behavior, or reusable knowledge discovered while working.

## Experiments / Investigations

Things worth testing or researching before deciding whether to implement them.

## Open Questions

Important unresolved questions or uncertainties.

## Planned / Todo

- [ ] Obtain macOS desktop packaging acceptance for the corrected Jewel0.37 pair. Original GitHub CI macOS rows were cancelled without a build log; no platform was disabled and no macOS pass is claimed.

Concrete work that is worth doing but is not part of the current task.

Use Markdown checkboxes where useful:

- [ ] Example item

## Done

- [x] Corrected and verified original JVM tests/Kover, Linux native package, Windows ARM64 and Windows x64 GraalVM/NSIS on b5c27e03 in CI49375420091. The Windows installer artifact was uploaded; this is CI acceptance, not a release. Full logs and precise macOS limitation are in docs/verification/2026-12-14-integrated-development.

- [x] Corrected all 10 original website lint errors on 2026-12-14. Original ESLint now reports 0 errors/0 warnings; TypeScript/Vite and all 1,944 Hebrew/English compatibility assertions pass. Rules, lock, theme provider and modal body preserved; see website/docs/verification/2026-12-14-website-lint.

- [x] Remediated the website dependency findings on 2026-12-14; final npm audit 0, production build and original Hebrew/English Navigation compatibility pass. See website/docs/verification/2026-12-14-dependency-watch/README.md for exact scope, source and raw evidence.

Completed items that are still useful to retain because they document an important decision, discovery, or implementation.

Example:

- [x] Example improvement
  - Implemented: YYYY-MM-DD
  - Commit/PR: ...
  - Notes: ...

## Archive

Older completed/superseded items that still have historical value.
