package com.example.kmpnewsdemo.persentation

import Article
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kmpnewsdemo.domain.AddToFavoritesUseCase
import com.example.kmpnewsdemo.domain.GetArticlesUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ArticleViewModel(
    private val getArticlesUseCase: GetArticlesUseCase,
    private val addToFavoritesUseCase: AddToFavoritesUseCase
): ViewModel() {

    private val _state: MutableStateFlow<ArticlesState> = MutableStateFlow(ArticlesState())
    val state: StateFlow<ArticlesState> = _state.asStateFlow()

    fun handleIntent(intent: ArticlesIntent){
        when(intent){
            is ArticlesIntent.LoadArticles -> loadArticles()
            is ArticlesIntent.AddToFavorites -> addToFavorites(intent.article)
            else -> {}
        }
    }

    private fun loadArticles() {
        viewModelScope.launch {

            _state.update { it.copy(isLoading = true) }

            getArticlesUseCase()
                .catch { error ->
                    _state.update { it.copy(isLoading = false, errorMessage = error.message) }
                }
                .collect { articles ->
                    _state.update { it.copy(isLoading = false, articles = articles) }
                }
        }
    }

    private fun addToFavorites(article: Article) {
        viewModelScope.launch {
            addToFavoritesUseCase(article)
        }
    }


}