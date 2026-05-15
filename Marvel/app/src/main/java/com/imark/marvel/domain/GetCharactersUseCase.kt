package com.imark.marvel.domain

import com.imark.marvel.data.MarvelRepository
import com.imark.marvel.data.model.CharactersResponse
import javax.inject.Inject

class GetCharactersUseCase @Inject constructor(
    private val repository: MarvelRepository
) {
    suspend operator fun invoke(offset: Int, limit: Int): CharactersResponse =
        repository.getCharacters(offset, limit)
}
