# Evidence archive

This repository holds product code, tests and real documentation only.
Agent evidence, validation captures, QA run outputs and logs are stored outside the code repository.

| | |
|---|---|
| Enforcement date | 2026-12-21 |
| Branch | `fix/ariel-v5-website-dependencies-20261214` |
| Parent commit | `6f82546ad71828c91cb900f7fb3ef7fd416a7e3d` |
| Files offloaded | 66 (369,627 bytes) |
| Server archive | `/mnt/development/projects/agent-evidence/repo-offload-20261221/Zayit/fix__ariel-v5-website-dependencies-20261214/evidence-delta.tar.zst` |
| Archive SHA256 | `92028d0bb23d8d685176e7e9ee9ceeb8553529a5922432cbaf0fa1b32826dcb1` |
| Manifest | `/mnt/development/projects/agent-evidence/repo-offload-20261221/Zayit/fix__ariel-v5-website-dependencies-20261214/MANIFEST.tsv` |

Restore any offloaded file: `git checkout 6f82546ad71828c91cb900f7fb3ef7fd416a7e3d -- <path>` (history is unchanged), or extract the archive.

Files referenced by code, scripts, CI workflows, Xcode/SPM/build manifests or agent instructions,
team docs (`ai-team`), license/provenance files, top-level guides and every path that exists in the
upstream project are kept in place.

New evidence and logs: write them to `/mnt/development/projects/agent-evidence/Zayit/<task>/` or to the
untracked `.reports/` folder of your worktree, and reference them from Asana by path and SHA256.
`.gitignore` and `.github/workflows/evidence-hygiene-guard.yml` (on both `pull_request` and `push`) enforce this.

See [`CODE_ATLAS.md`](CODE_ATLAS.md) and `.github/code-atlas/current/` for the live repository catalog.
