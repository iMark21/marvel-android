package com.imark.marvel.data.network

import com.imark.marvel.core.Constants
import com.imark.marvel.data.model.CharactersResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class MarvelService @Inject constructor(private val api: MarvelApiClient) {

    suspend fun getCharacters(offset: Int, limit: Int): CharactersResponse {
        return withContext(Dispatchers.IO) {
            val filter = mutableMapOf<String, String>()
            filter["ts"] = Constants.ts
            filter["apikey"] = Constants.API_KEY
            filter["hash"] = Constants.hash()
            filter["offset"] = offset.toString()
            filter["limit"] = limit.toString()
            api.getCharacters(filter).body()?.data
                ?: CharactersResponse(emptyList(), offset, 0, 0, limit)
        }
    }
}
