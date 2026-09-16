package com.example.lab_activity_10.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.lab_activity_10.core.AppResult
import com.example.lab_activity_10.data.network.NetworkModule
import com.example.lab_activity_10.data.repository.ChatRepositoryImpl
import com.example.lab_activity_10.data.local.AppDatabase
import com.example.lab_activity_10.domain.ChatRepository
import kotlinx.coroutines.launch

class ChatViewModel(
    private val repository: ChatRepository // GIVEN
) : ViewModel() {
    var uiState: ChatUiState by mutableStateOf(ChatUiState.Loading) // GIVEN
        private set
    var myName: String by mutableStateOf("") // GIVEN — the name typed in the app
        private set
    var draft: String by mutableStateOf("") // GIVEN — the message being typed
        private set
    var errorMessage: String? by mutableStateOf(null)
        private set

    fun onNameChange(value: String) { myName = value } // GIVEN
    fun onDraftChange(value: String) { draft = value } // GIVEN
    fun clearError() { errorMessage = null }

    init { load() } // GIVEN

    fun load() {
        viewModelScope.launch {
            uiState = ChatUiState.Loading
            uiState = when (val r = repository.getMessages()) {
                is AppResult.Success -> {
                    if (r.data.isEmpty()) ChatUiState.Empty else ChatUiState.Ready(r.data)
                }
                AppResult.Failure.NoInternet -> ChatUiState.Error("No internet connection.")
                AppResult.Failure.Timeout -> ChatUiState.Error("The server took too long.")
                is AppResult.Failure -> ChatUiState.Error("Something went wrong.")
            }
        }
    }

    fun send() {
        if (myName.isBlank() || draft.isBlank()) return
        viewModelScope.launch {
            when (val r = repository.sendMessage(myName, draft)) {
                is AppResult.Success -> {
                    draft = ""
                    load()
                }
                is AppResult.Failure -> {
                    val msg = when (r) {
                        AppResult.Failure.NoInternet -> "No internet connection."
                        AppResult.Failure.Timeout -> "The server took too long."
                        is AppResult.Failure.Unknown -> r.message ?: "Could not send."
                    }
                    if (uiState is ChatUiState.Ready) {
                        errorMessage = msg
                    } else {
                        uiState = ChatUiState.Error(msg)
                    }
                }
            }
        }
    }

    fun delete(id: String) {
        viewModelScope.launch {
            repository.deleteMessage(id)
            load()
        }
    }

    fun clearAll() {
        val currentState = uiState
        if (currentState is ChatUiState.Ready) {
            viewModelScope.launch {
                currentState.messages.forEach { repository.deleteMessage(it.id) }
                load()
            }
        }
    }

    companion object { // GIVEN (read it, do not change it)
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val context = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY]
                    ?: throw IllegalArgumentException("Application context missing")
                val database = AppDatabase.getDatabase(context)
                ChatViewModel(
                    ChatRepositoryImpl(NetworkModule.chatApi, database.messageDao())
                )
            }
        }
    }
}
