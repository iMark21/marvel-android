# MAR-002 — Pager (infinite-scroll pagination for the heroes list)

> Version: 1.0. Story `MAR-002` in `../BACKLOG.md`.

## 1. Problem

The heroes list loads exactly one page and stops. `CharactersListViewModel.onCreate()`
calls the use case once, `MarvelService.getCharacters()` sends only the Marvel
auth params (`ts`, `apikey`, `hash`) with no `offset`/`limit`, and
`MainActivity` replaces the whole list on every emission
(`characterList.clear()` then `addAll`). The user sees the first ~20 heroes and
can never reach the rest of the catalog. The original author flagged this:
`develop@2e328f6 "First use case implemented without pager"`.

## 2. Solution (high level)

Thread `offset` (and a fixed `limit`) through the existing
`ui → domain → data` layering and accumulate pages in the ViewModel:

1. `MarvelApiClient` already takes a `@QueryMap` — no Retrofit signature change.
2. `MarvelService.getCharacters(offset, limit)` adds `offset` and `limit` to
   the filter map.
3. `MarvelRepository.getCharacters(offset, limit)` and
   `GetCharactersUseCase(offset, limit)` forward the params.
4. `CharactersListViewModel` keeps `currentOffset`, exposes
   `loadNextPage()`, **appends** to a backing list, and guards against
   concurrent / past-the-end loads.
5. `MainActivity` attaches a scroll listener that calls `loadNextPage()` when
   the user nears the end of the `RecyclerView`.

The server contract is unchanged: `CharactersResponse` already returns
`offset`, `count`, `total`, `limit`.

## 3. Roles

- **End user**: scrolls the heroes list and expects it to keep loading.
- **Marvel API**: returns a page given `offset` + `limit` plus the existing
  auth triple.

## 4. Functional requirements

- **FR-1** Page size is `20` (`Constants.PAGE_LIMIT`), the Marvel default.
- **FR-2** First load fetches `offset=0`. Each subsequent `loadNextPage()`
  fetches `offset = currentOffset + PAGE_LIMIT`.
- **FR-3** Results are **appended**, never replaced. Scrolling never discards
  already-loaded heroes.
- **FR-4** `loadNextPage()` is a no-op while a page request is in flight
  (single-flight guard).
- **FR-5** `loadNextPage()` is a no-op once `currentOffset >= total` returned
  by the API (end of catalog).
- **FR-6** A page request triggers when the last visible item index is within
  `PAGE_LIMIT / 4` (5) of the end of the adapter.
- **FR-7** `isLoading` is `true` only while a request is in flight.

## 5. Non-functional requirements

- **Layering**: no Retrofit/`MarvelApiClient` reference from `ui/` or
  `domain/`. Params flow through the use case, not around it.
- **Threading**: the network call stays on `Dispatchers.IO`
  (`MarvelService` already does `withContext(Dispatchers.IO)`).
- **Backward behavior**: the first screenful must look identical to today
  (same 20 heroes, same order).

## 6. Out of scope

- Replacing `notifyDataSetChanged()` with `DiffUtil` (separate refactor story).
- Pull-to-refresh / re-fetching page 0.
- Error UI / retry (the existing code already swallows errors to
  `emptyList()`; not regressed, not improved here).
- Room caching of pages (that is **MAR-004**).

## 7. Contracts

- **Marvel API**: `GET /v1/public/characters?ts&apikey&hash&offset&limit`.
  `data.total` is the authoritative catalog size for the end-of-list guard.

## 8. Acceptance

See [`acceptance/MAR-002-pager.feature`](acceptance/MAR-002-pager.feature).
