# SH-001 — Marvel login

## 1. Problem
Users see anonymous content. Favorites and last-read comics need a session
tied to a Marvel API account.

## 2. Solution
Email + password screen against the Marvel public API. Session token
encrypted in EncryptedSharedPreferences, 24h expiry.

## 3. Acceptance
- Empty email or password disables the Login button.
- HTTP 200 navigates to the comics list.
- HTTP 401 shows a clear error.
