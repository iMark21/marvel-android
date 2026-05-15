package com.imark.marvel.ui.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.imark.marvel.core.Constants
import com.imark.marvel.data.model.Character
import com.imark.marvel.domain.GetCharactersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CharactersListViewModel @Inject constructor(
    private val getCharactersUseCase: GetCharactersUseCase
) : ViewModel() {

    val characters = MutableLiveData<List<Character>>()
    val isLoading = MutableLiveData<Boolean>()

    private val accumulated = mutableListOf<Character>()
    private var currentOffset = 0
    private var total = Int.MAX_VALUE
    private var loading = false

    fun onCreate() {
        loadNextPage()
    }

    fun loadNextPage() {
        // FR-4 single-flight guard; FR-5 stop at end of catalog.
        if (loading || currentOffset >= total) return

        loading = true
        isLoading.postValue(true)
        viewModelScope.launch {
            val page = getCharactersUseCase(currentOffset, Constants.PAGE_LIMIT)
            total = page.total
            currentOffset += Constants.PAGE_LIMIT
            accumulated.addAll(page.results)        // FR-3 append, never replace
            characters.postValue(accumulated.toList())
            loading = false
            isLoading.postValue(false)
        }
    }
}
