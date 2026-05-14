package com.imark.marvel.auth

class LoginViewModel(private val auth: AuthRepository) : ViewModel() {
  fun login(email: String, password: String): Result<Session> = auth.login(email, password)
}
