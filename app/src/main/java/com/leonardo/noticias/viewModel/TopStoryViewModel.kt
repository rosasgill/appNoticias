package com.leonardo.noticias.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.leonardo.noticias.repository.TopStoryRepository
import com.leonardo.noticias.serializers.ApiResponseSerializer
import com.leonardo.noticias.serializers.TopStorySerializer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TopStoryViewModel: ViewModel() {
    private val _topStoryList = MutableStateFlow<ApiResponseSerializer<TopStorySerializer>>(
        ApiResponseSerializer())
    val topStoryList = _topStoryList.asStateFlow()
    private val repository = TopStoryRepository()

    init {
        getAll()
    }

    private fun getAll(){
        viewModelScope.launch {
            _topStoryList.value = repository.getAll("arts")
        }
    }

}