package com.example.playlist_maker_android_gedievkarim.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playlist_maker_android_gedievkarim.domain.api.TracksRepository
import com.example.playlist_maker_android_gedievkarim.domain.model.Track
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class SearchState {
    object Initial : SearchState()
    object Searching : SearchState()
    data class Success(val foundList: List<Track>) : SearchState()
    data class Fail(val error: String) : SearchState()
}

class SearchViewModel(
    private val trackRepository: TracksRepository
) : ViewModel() {

    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState: StateFlow<SearchState> = _searchScreenState.asStateFlow()

    fun searchTracks(query: String) {
        viewModelScope.launch(Dispatchers.IO) {
            _searchScreenState.value = SearchState.Searching
            try {
                val result = trackRepository.searchTracksContains(query)
                _searchScreenState.value = SearchState.Success(result)
            } catch (e: Exception) {
                _searchScreenState.value = SearchState.Fail("Ошибка при поиске: ${e.message}")
            }
        }
    }

    fun findTrackById(id: Long): Track? {
        val state = _searchScreenState.value
        return if (state is SearchState.Success) {
            state.foundList.firstOrNull { it.id == id }
        } else null
    }

    fun clearSearch() {
        _searchScreenState.value = SearchState.Initial
    }
}