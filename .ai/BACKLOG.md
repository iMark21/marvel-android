# marvel-android — Backlog

Stories `MAR-NNN`. One story = one acceptance feature in `specs/acceptance/`.
Migrated from the README "TO-DO List" on sdd-harness adoption.

## Status convention

- `todo` — pending
- `in-progress` — in flight (only one active per phase)
- `done` — implemented + verified against acceptance
- `parked` — postponed with reason
- `cut` — out of MVP scope

## Active

| ID | Title | Status | Spec | Phase |
|---|---|---|---|---|
| MAR-001 | Heroes list from `/v1/public/characters` | done | (pre-SDD; `develop@2e328f6`) | F0 |
| MAR-002 | Pager — infinite scroll pagination for the heroes list | in-progress | `specs/MAR-002-pager.md` | F1 |
| MAR-003 | Hero detail screen | todo | TBD | F2 |
| MAR-004 | Room database cache for the heroes list | todo | TBD | F3 |
| MAR-005 | Unit tests (use case + repository + view-model) | todo | TBD | F3 |
| MAR-006 | UI tests (heroes list + pagination) | todo | TBD | F4 |

## Out of scope

- Authentication / user accounts (the `feat/marvel-login` branch is an SDD
  demo, not product scope).
- Offline-first beyond the MAR-004 Room cache.
- Tablet / large-screen layouts.

## Next actions

1. ~~Migrate README TODO into MAR-NNN stories.~~ done (this adoption).
2. MAR-002 Pager: spec written, implement against the existing
   `ui -> domain -> data` layering.
3. After MAR-002 verifies, pick MAR-003 (hero detail).
