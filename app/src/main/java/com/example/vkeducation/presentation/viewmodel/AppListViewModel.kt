package com.example.vkeducation.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.vkeducation.data.repository.AppRepositoryImpl
import com.example.vkeducation.domain.model.App
import com.example.vkeducation.domain.repository.AppRepository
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

    private val repository: AppRepository = AppRepositoryImpl()

    private val _state = MutableStateFlow<AppListState>(AppListState.Loading)
    val state: StateFlow<AppListState> = _state.asStateFlow()

    private val _events = Channel<AppListEvent>()
    val events = _events.receiveAsFlow()

    init {
        loadApps()
    }

    private fun loadApps() {
        val apps = repository.getApps()
        _state.value = AppListState.Success(apps)
    }

    fun onLogoClick(appName: String) {
        viewModelScope.launch {
            _events.send(AppListEvent.ShowSnackbar("Логотип: $appName"))
        }
    }
}