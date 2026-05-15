package com.imark.marvel.data

import com.imark.marvel.data.model.CharactersResponse
import com.imark.marvel.data.network.MarvelService
import javax.inject.Inject

class MarvelRepository @Inject constructor(
    private val api: MarvelService
) {

    suspend fun getCharacters(offset: Int, limit: Int): CharactersResponse {
        return api.getCharacters(offset, limit)
    }
}
