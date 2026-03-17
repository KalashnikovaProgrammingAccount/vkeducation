package com.example.vkeducation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

sealed interface AppListState {
    data object Loading : AppListState
    data class Success(val apps: List<App>) : AppListState
}

sealed interface AppListEvent {
    data class ShowSnackbar(val message: String) : AppListEvent
}

class AppListViewModel : ViewModel() {

    private val _state = MutableStateFlow<AppListState>(AppListState.Loading)
    val state: StateFlow<AppListState> = _state.asStateFlow()

    private val _events = Channel<AppListEvent>()
    val events = _events.receiveAsFlow()


    private val apps = listOf(
        App(1, "СберБанк Онлайн – с Салютом", "Больше чем банк", "Финансы", Icons.Default.AccountBalance),
        App(2, "Яндекс.Браузер — с Алисой", "Быстрый и безопасный браузер", "Инструменты", Icons.Default.Language),
        App(3, "Почта Mail.ru", "Почтовый клиент для любых ящиков", "Инструменты", Icons.Default.Email),
        App(4, "Яндекс Навигатор", "Парковки и заправки – по пути", "Транспорт", Icons.Default.Map),
        App(5, "Мой МТС", "Мой МТС — центр экосистемы МТС", "Инструменты", Icons.Default.Phone),
        App(6, "Яндекс — с Алисой", "Яндекс — поиск всегда под рукой", "Инструменты", Icons.Default.Search)
    )

    init {
        _state.value = AppListState.Success(apps)
    }

    fun onLogoClick(appName: String) {
        viewModelScope.launch {
            _events.send(AppListEvent.ShowSnackbar("Логотип: $appName"))
        }
    }
}