package com.leonardo.noticias

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.leonardo.noticias.serializers.TopStorySerializer
import com.leonardo.noticias.ui.theme.NoticiasTheme
import com.leonardo.noticias.view.TopStoryListItem
import com.leonardo.noticias.view.TopStoryScreen
import com.leonardo.noticias.viewModel.MainViewModel
import com.leonardo.noticias.viewModel.TopStoryViewModel

class MainActivity : ComponentActivity() {
    private val viewModel by viewModels <MainViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        installSplashScreen().apply {
            setKeepOnScreenCondition {
                !viewModel.isReady.value
            }
        }
        setContent {
            NoticiasTheme {
                val topStoryViewModel by viewModels <TopStoryViewModel>()
                TopStoryScreen(topStoryViewModel)
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    NoticiasTheme{

    }
}