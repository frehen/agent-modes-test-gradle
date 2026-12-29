# AGENTS.md

- The check is `./gradlew check`; it passes before you say you're done. It needs Docker: the tests start Postgres with Testcontainers.
- Run the app with `./gradlew bootTestRun` (Postgres in a container), on http://localhost:8080: the API is `/api/notes`, the page is `/`.
- Follow `CODING_STANDARDS.md`, including its commit convention.

## Agent skills

### Issue tracker

Issues and specs live in this repo's GitHub Issues (the `gh` CLI). See `docs/agents/issue-tracker.md`.

### Triage labels

The five default triage labels, each named as its role (`needs-triage`, `needs-info`, `ready-for-agent`, `ready-for-human`, `wontfix`). See `docs/agents/triage-labels.md`.

### Domain docs

Single-context: one `GLOSSARY.md` and `docs/adr/` at the repo root. See `docs/agents/domain.md`.
