# marvel-android — Product Vision

## Tagline

A native Android client for browsing Marvel super heroes, built as a learning
vehicle for modern Android best practices (MVVM, Coroutines, Hilt, LiveData,
Retrofit).

## North Star

A developer who has never seen this repo can clone it, read `.ai/`, and within
an hour know what the app does, how it is layered, and which TODO to pick up
next — then ship that TODO through the SDD loop without breaking the existing
architecture.

## Non-Goals

- **Not a production app.** No Play Store release; the Marvel API key is
  developer-supplied via `core/Constants.kt`, not shipped.
- **No offline-first.** A Room cache is a planned enhancement, not a core
  requirement (see backlog).
- **No authentication / user accounts.** The Marvel public API is read-only
  here; the earlier login experiment (`feat/marvel-login`) is an SDD demo
  branch, not a product direction.
- **No tablet / large-screen layouts** in the current scope.

## Audience

1. **The author**, learning idiomatic Android + Kotlin (primary).
2. **Reviewers / interviewers** reading the codebase as a portfolio piece.
3. **Any AI runtime** operating the repo through `.ai/`.

## Architecture (as observed)

Clean-ish layering already in place:

```
ui/        -> MainActivity + CharactersListViewModel + RecyclerView adapter/holder
domain/    -> GetCharactersUseCase (single responsibility, injected repository)
data/      -> MarvelRepository -> MarvelService -> MarvelApiClient (Retrofit)
core/      -> Constants (API key, ts, MD5 hash for Marvel auth)
di/        -> NetworkModule (Hilt)
```

Stack: Kotlin, Coroutines, Hilt, Retrofit2 + Gson, Picasso, AndroidX
Navigation, ViewModel + LiveData.

## Philosophy

- **Specs are the contract.** This repo predates SDD; from adoption onward,
  every feature on a `feat/*` branch ships with its spec (the pre-commit hook
  enforces it).
- **Respect the existing layering.** New features extend `ui -> domain -> data`,
  they do not bypass it (e.g. no Retrofit calls from a ViewModel).
- **The README TODO list is the source of truth for scope** until migrated
  into `BACKLOG.md` (done as part of adoption).

## Success metrics (subjective)

- Each remaining README TODO becomes a tracked `MAR-NNN` story with a spec.
- No feature regresses the heroes-list flow that already works.
