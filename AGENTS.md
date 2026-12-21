# Repository Guidelines

## Project Structure & Module Organization
- `SeforimApp/`: Kotlin Multiplatform app (Compose). Shared code in `src/commonMain`, desktop in `src/jvmMain`, Android in `src/androidMain`.
- `SeforimLibrary/`: composite build providing domain + persistence (`core`, `dao`, `generator`), consumed as `io.github.kdroidfilter.seforimlibrary:*`.
- Shared modules: `htmlparser/`, `icons/`, `logger/`, `navigation/`, `pagination/`, `texteffects/`, `jewel/`, `network/`.
- Codegen: `cataloggen/` generates `PrecomputedCatalog.kt` used by the app.
- Tests live next to code under `src/<target>Test/kotlin` (e.g., `SeforimApp/src/jvmTest`).

## Build, Test, and Development Commands
- `./gradlew build` — build all modules.
- `./gradlew :SeforimApp:run` — run the desktop app.
- `./gradlew :SeforimApp:hotRunJvm` / `./gradlew :SeforimApp:reload` — desktop hot reload loop.
- `./gradlew :SeforimApp:installDebug` — install Android debug build.
- `./gradlew :SeforimApp:jvmTest` (or `./gradlew test`) — run tests (desktop-only or all).
- `./gradlew :SeforimApp:lint` — run static checks.
- `SEFORIM_DB=/path/to/seforim.db ./gradlew :cataloggen:generatePrecomputedCatalog` — regenerate the precomputed catalog.

## Coding Style & Naming Conventions
- Kotlin + Compose; 4-space indentation; keep lines ~120 chars.
- Naming: `PascalCase` for types/composables, `camelCase` for functions/properties, `UPPER_SNAKE_CASE` for constants.
- UI: prefer `SomethingView` and `SomethingViewModel` naming patterns.
- Keep shared logic in `commonMain`; avoid leaking platform-specific types across source sets.
- DI uses Metro (`AppGraph`, `@Provides`); access via `LocalAppGraph` (avoid singletons).

## Localization & Resources
- Never hardcode user-visible text; add keys to `SeforimApp/src/commonMain/composeResources/strings.xml`.
- The required locale for user-facing text is Hebrew (`he`); provide Hebrew strings for all new keys.

## Testing Guidelines
- Use Kotlin Test (and Compose UI testing where applicable); keep tests small and focused.
- Naming: mirror the source name with `...Test.kt` (e.g., `BookContentViewModelTest.kt`).

## Commit & Pull Request Guidelines
- Git history favors imperative subjects (often `Refactor: ...`, `Add ...`, `Fix ...`); keep the first line scannable.
- PRs should include: what changed, modules touched, linked issues, screenshots/GIFs for UI changes, and verification steps (e.g., `:SeforimApp:run`).

## Security & Configuration Tips
- Do not commit secrets or API keys; keep machine-specific settings in `local.properties`.

## Living Project Board

`PROJECT_BOARD.md` is this repository's shared living project board. Before starting substantial work, scan it for relevant context. During normal work, agents should proactively add concise, actionable entries when they discover something with genuine future value, including:

- useful technical discoveries
- optimization opportunities
- implementation tricks
- architectural ideas
- possible future improvements
- experiments worth running
- unresolved issues or questions
- follow-up work that should not be lost

Do this proactively even when the discovery is incidental to the current task. Do not add trivial observations, temporary debugging chatter, information already documented elsewhere, generic suggestions with no project relevance, or every step performed during a task. The board supports memory but is not a source of truth when repository code, documentation, or current state contradicts it.

When an item is implemented, mark it complete and optionally record the date and commit/PR, moving it to `Done` when useful. Delete or archive obsolete entries when appropriate.

Updating `PROJECT_BOARD.md` as a side effect of another task is allowed and encouraged when a worthwhile discovery is made. Recording an idea is allowed; implementing unrelated ideas is not.

Preserve all existing repository-specific instructions.

<!-- itorah-hygiene-and-catalog-policy-20261221 -->
## Repository Cleanliness, Order & Cataloging Rules (Mandatory)

1. **Product Code, Tests & Real Docs Only (`EVIDENCE_ARCHIVE.md`):**
   - Never commit agent evidence, validation captures, QA run outputs, screenshots/videos, or logs into this repository (`evidence/`, `Evidence/`, `Verification/`, `artifacts/`, `reports/`, `docs/**/validation/`, `Documentation/Validation/`, `Documentation/QA/`, `*.log`, `*.stdout`, `*.stderr`, `*.ips`, `*.xcresult/` outside `Tests/`/`Fixtures/`/`testdata/`).
   - Store all evidence outside Git under `/mnt/development/projects/agent-evidence/Zayit/<task>/` or untracked `.reports/`, and cite exact path + `SHA-256` in Asana.
2. **Branch & Structural Order:**
   - Always branch from an up-to-date, cleaned branch that already contains `EVIDENCE_ARCHIVE.md`, `CODE_ATLAS.md`, and `.github/workflows/evidence-hygiene-guard.yml`. Never branch from stale pre-cleanup commits.
   - Never commit duplicate root files (`* (2).*` such as `CLAUDE (2).md`), stray root logs/archives, or new top-level case-sensitivity collisions (`Docs/` vs `docs/`, `Scripts/` vs `scripts/`, `Tools/` vs `tools/`).
   - Keep local worktrees minimal and clean up temporary worktrees after pushing.
3. **Code Cataloging (`CODE_ATLAS.md` & `.github/code-atlas/current/`):**
   - Consult [`CODE_ATLAS.md`](CODE_ATLAS.md) and the live branch catalog ([`MODULES.md`](.github/code-atlas/current/MODULES.md) · [`TREE.txt`](.github/code-atlas/current/TREE.txt) · [`paths.tsv`](.github/code-atlas/current/paths.tsv) · [`symbols.tsv`](.github/code-atlas/current/symbols.tsv)) BEFORE broad searches or structural edits to respect module ownership and Upstream/Downstream boundaries.
   - Refresh the catalog when adding major modules, targets, or long-lived branches (`/mnt/development/tooling/bin/enforce_repo_hygiene_atlas.py`).
4. **Automated Enforcement:**
   - `.gitignore` and [`.github/workflows/evidence-hygiene-guard.yml`](.github/workflows/evidence-hygiene-guard.yml) (running on both `pull_request` and `push`) enforce these rules. Never delete, weaken, or bypass them.
5. **Continuous Sync, Merge & Zero-Loss Rules:**
   - Commit and push scoped work to `origin` at every milestone and before ending any session or handoff; never leave unique code stranded only in local worktrees or `/tmp`.
   - Before starting work and before opening/updating a PR, run `git fetch origin` and merge the active canonical integration base (`git merge --no-edit origin/<base>`) so branches never drift.
   - Never delete a worktree unless `git status --porcelain` is clean AND exact `HEAD` SHA is verified on GitHub (otherwise preserve to `sync/<host>-preserve-<date>/<slug>`). Never force-push shared branches; merges to `main`/release and signing require explicit owner approval.
<!-- /itorah-hygiene-and-catalog-policy-20261221 -->
