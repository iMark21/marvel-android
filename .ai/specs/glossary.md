# marvel-android — Glossary

Vocabulary shared across product, code, and contributor onboarding. If a term appears in specs/code/ADRs and isn't here, add it.

| Term | Definition |
|---|---|
| **Character** | A Marvel super hero. Domain/data model `data/model/CharactersResponse.kt` → `Character(id, name, description, thumbnail)`. The UI calls them "heroes". |
| **Thumbnail** | `Character.thumbnail`; `getURL()` returns `"$path.$extension"`, loaded by Picasso. |
| **Heroes list** | The single screen the app currently has: a `RecyclerView` of `Character`s in `MainActivity`. |
| **Pager / pagination** | Loading the heroes list in pages using the Marvel API `offset` + `limit` query params, appending each page as the user scrolls. The subject of MAR-002. |
| **`offset` / `limit`** | Marvel API paging params. `CharactersResponse` already returns `offset`, `count`, `total`, `limit` — the server contract supports paging; only the client wiring is missing. |
| **UseCase** | `domain/GetCharactersUseCase` — single-purpose, Hilt-injected, delegates to the repository. New params flow through here, not around it. |
| **Repository** | `data/MarvelRepository` — the only thing the domain layer talks to for data. |
| **Service** | `data/network/MarvelService` — builds the Marvel auth filter (`ts`, `apikey`, `hash`) and calls the Retrofit client on `Dispatchers.IO`. |
| **SDD** | Spec-Driven Development. Adopted on this repo via sdd-harness; the pre-commit hook blocks `feat/*` commits that touch code without a spec. |
| **Story (MAR-NNN)** | A unit of work in `BACKLOG.md`. One story = one acceptance feature under `specs/acceptance/`. |
