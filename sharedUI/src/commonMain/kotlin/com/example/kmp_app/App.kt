package com.example.kmp_app

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.kmp_app.presentation.ArticlesScreen
import com.example.kmpnewsdemo.data.local.appContext
import com.example.kmpnewsdemo.persentation.ArticleViewModel
import org.koin.compose.viewmodel.koinViewModel


import org.koin.core.context.GlobalContext
import com.example.kmpnewsdemo.di.initKoin

@Composable
fun App() {
    if (GlobalContext.getOrNull() == null) {
        initKoin()
    }
    MaterialTheme {
        val viewModel = koinViewModel<ArticleViewModel>()
        ArticlesScreen(
            onAboutButtonClick = { },
            articlesStateFlow = viewModel.state,
            onIntent = { intent ->
                viewModel.handleIntent(intent)
            }
        )

    }
}
