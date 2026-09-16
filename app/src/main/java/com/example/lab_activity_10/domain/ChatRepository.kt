package com.example.lab_activity_10.domain

import com.example.lab_activity_10.core.AppResult

interface ChatRepository { // GIVEN (read it, do not change it)
    suspend fun getMessages(): AppResult<List<Message>>
    suspend fun sendMessage(sender: String, text: String): AppResult<Unit>
    suspend fun deleteMessage(id: String): AppResult<Unit>
}
