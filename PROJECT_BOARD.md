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

- [ ] Finish desktop packaging qualification for the corrected Jewel0.37 pair: original application/JVM tests, Linux and Windows ARM64 jobs passed at ed63edd6; Windows x64 needs the supported Nucleus GraalVM/MSVC setup and macOS has no accepted run yet.

Concrete work that is worth doing but is not part of the current task.

Use Markdown checkboxes where useful:

- [ ] Example item

## Done

Completed items that are still useful to retain because they document an important decision, discovery, or implementation.

Example:

- [x] Example improvement
  - Implemented: YYYY-MM-DD
  - Commit/PR: ...
  - Notes: ...

## Archive

Older completed/superseded items that still have historical value.
