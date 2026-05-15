# marvel-android — Context (living state)

> The **mirror**: this file reflects the live state of the project. Update it on every phase close via [`commands/phase-close.md`](commands/phase-close.md). See [`notes/governance-mirror.md`](notes/governance-mirror.md) for the discipline.

## Current state

**Phase:** F1 — Pager (MAR-002)
**Branch:** `chore/adopt-sdd-harness` (scaffold) → `feat/characters-pager` (feature)
**Last update:** 2026-05-16

## Done

- [x] sdd-harness scaffold installed (`.ai/` + CLAUDE.md + AGENTS.md)
- [x] Context bootstrapped from the repo itself (cold-start: no prior knowledge of the codebase)
- [x] README "TO-DO List" migrated into `BACKLOG.md` as MAR-001..MAR-006
- [x] MAR-001 (heroes list) recognized as pre-SDD done (`develop@2e328f6 "First use case implemented without pager"`)

## Immediate next

- MAR-002 Pager: spec at `specs/MAR-002-pager.md`, acceptance at `specs/acceptance/MAR-002-pager.feature`.
- Implement against existing layering: add `offset`/`limit` to `MarvelApiClient` → `MarvelService` → `MarvelRepository` → `GetCharactersUseCase` → `CharactersListViewModel` (accumulate pages) → `MainActivity` (scroll listener).

## Decisions taken

- **D1**: Adopt sdd-harness on a legacy unmaintained repo (last commit 2021) as a real cold-start. Context is inferred from source, not from tribal knowledge.
- **D2**: The Marvel API already returns `offset/count/total/limit` in `CharactersResponse` — pagination is a client-side wiring problem, not a new data contract. Spec reflects this.
- **D3**: `feat/marvel-login` stays a parked SDD-demo branch; it is not merged and not product scope.

## Open risks

| Risk | Mitigation |
|---|---|
| No Android toolchain in the adoption environment — cannot run `./gradlew assemble` | `verify` for MAR-002 is documented as manual-on-device, like any hardware-dependent acceptance; the spec/code discipline still holds |
| Marvel API key is empty in `core/Constants.kt` | Out of scope for this story; pagination logic is testable independent of a live key |
| `notifyDataSetChanged()` on every page is inefficient | Noted in the spec "Out of scope"; a `DiffUtil` refactor is a separate story |
