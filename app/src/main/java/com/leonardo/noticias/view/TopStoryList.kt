package com.leonardo.noticias.view

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.leonardo.noticias.serializers.TopStorySerializer

@Composable
fun TopStoryList (topStories: List<TopStorySerializer>){
    LazyColumn (
        modifier = Modifier
            .fillMaxSize(),
            contentPadding = PaddingValues(vertical = 8.dp)
    ){
        items(topStories){ topStory ->
                TopStoryListItem(topStory)
        }
    }
}