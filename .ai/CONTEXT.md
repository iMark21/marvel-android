# marvel-android — Context (living state)

> The **mirror**: this file reflects the live state of the project. Update it on every phase close via [`commands/phase-close.md`](commands/phase-close.md). See [`notes/governance-mirror.md`](notes/governance-mirror.md) for the discipline.

## Current state

**Phase:** F2 — Hero detail (MAR-003) — F1 closed
**Branch:** `develop`
**Last update:** 2026-05-16

## Done

- [x] sdd-harness scaffold installed (`.ai/` + CLAUDE.md + AGENTS.md)
- [x] Context bootstrapped from the repo itself (cold-start: no prior knowledge of the codebase)
- [x] README "TO-DO List" migrated into `BACKLOG.md` as MAR-001..MAR-006
- [x] MAR-001 (heroes list) recognized as pre-SDD done (`develop@2e328f6 "First use case implemented without pager"`)

## Done (F1 — Pager)

- [x] MAR-002 spec + acceptance written, code threaded offset/limit through ui→domain→data, accumulation + single-flight + end guard, scroll listener.
- [x] SDD gate verified on this repo: code-only commit blocked, spec+code passed.
- [x] Acceptance: 6/6 scenarios verified statically; layering clean (no Retrofit ref from ui/ or domain/). Build/run is manual-on-device (no toolchain here).

## Immediate next

- MAR-003 Hero detail screen (F2): tapping a `Character` opens a detail view with name, description, thumbnail. New `feat/hero-detail` branch, spec first.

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
