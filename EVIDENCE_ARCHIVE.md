# Evidence archive

This repository holds product code, tests and real documentation only.
Agent evidence, validation captures, QA run outputs and logs are stored outside the code repository.

| | |
|---|---|
| Enforcement date | 2026-12-21 |
| Branch | `itorah02/zayit-desktop-search-sol-fb345a15` |
| Parent commit | `084aba27e70e449880c4dbe9ab9f7f7c88b9e7c8` |
| Files offloaded | 66 (369,627 bytes) |
| Server archive | `/mnt/development/projects/agent-evidence/repo-offload-20261221/Zayit/itorah02__zayit-desktop-search-sol-fb345a15/deduplicated-in-repo-blob-index-and-git-parent` |
| Archive SHA256 | `-` |
| Manifest | `/mnt/development/projects/agent-evidence/repo-offload-20261221/Zayit/itorah02__zayit-desktop-search-sol-fb345a15/MANIFEST.tsv` |

Restore any offloaded file: `git checkout 084aba27e70e449880c4dbe9ab9f7f7c88b9e7c8 -- <path>` (history is unchanged), or extract the archive.

Files referenced by code, scripts, CI workflows, Xcode/SPM/build manifests or agent instructions,
team docs (`ai-team`), license/provenance files, top-level guides and every path that exists in the
upstream project are kept in place.

New evidence and logs: write them to `/mnt/development/projects/agent-evidence/Zayit/<task>/` or to the
untracked `.reports/` folder of your worktree, and reference them from Asana by path and SHA256.
`.gitignore` and `.github/workflows/evidence-hygiene-guard.yml` (on both `pull_request` and `push`) enforce this.

See [`CODE_ATLAS.md`](CODE_ATLAS.md) and `.github/code-atlas/current/` for the live repository catalog.
