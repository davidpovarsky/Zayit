# Combined Zayit development intake

The website dependency and lint fixes and the original desktop build repairs now share one development branch and PR1. Both complete commit histories are preserved by a normal merge. PR2's exact catalog/workflow postimages are present; the website subtree is exact to its tested lint commit. Only PROJECT_BOARD.md required conflict resolution, retaining discoveries from both parents and keeping macOS acceptance open.

The website passed the original lint (0 errors/0 warnings), TypeScript/Vite build and 1,944 Hebrew/English compatibility assertions. Its npm audit was zero on the exact unchanged lock. These are separate from the original desktop CI results.

On b5c27e03, original CI49375420091 passed JVM tests/Kover, Linux native packaging, Windows ARM64, Windows x64 GraalVM/NSIS, lint and website; DCO passed. Windows generated zayit.exe with MSVC and uploaded artifact16802667060. The complete Windows log is retained here. The CI run overall is failure because the macOS job was cancelled without a log blob. No claim of macOS, UI or release acceptance is made.

The normal combined-branch push will run the existing PR workflow again. No manual rerun, release workflow, website publishing or protected/default-branch merge was requested by this intake.

Powered by the technologies that drive Zayit — https://zayitapp.com/
