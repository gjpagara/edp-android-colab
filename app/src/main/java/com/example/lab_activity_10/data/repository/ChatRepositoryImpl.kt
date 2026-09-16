package com.example.lab_activity_10.data.repository

import com.example.lab_activity_10.core.AppResult
import com.example.lab_activity_10.data.network.ChatApiService
import com.example.lab_activity_10.data.network.dto.NewMessageDto
import com.example.lab_activity_10.data.network.dto.toDomain
import com.example.lab_activity_10.data.network.dto.toEntity
import com.example.lab_activity_10.data.local.MessageDao
import com.example.lab_activity_10.domain.ChatRepository
import com.example.lab_activity_10.domain.Message
import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

class ChatRepositoryImpl(
    private val api: ChatApiService,
    private val dao: MessageDao
) : ChatRepository {

    override suspend fun getMessages(): AppResult<List<Message>> {
        val result = safeCall { api.getMessages().toDomain() }
        if (result is AppResult.Success) {
            dao.insertAll(result.data.map { it.toEntity() })
            return result
        }
        val saved = dao.getAll().map { it.toDomain() }
        return if (saved.isNotEmpty()) {
            AppResult.Success(saved)
        } else {
            result
        }
    }

    override suspend fun sendMessage(sender: String, text: String): AppResult<Unit> = safeCall {
        val dto = NewMessageDto(
            sender = sender,
            text = text,
            createdAt = System.currentTimeMillis()
        )
        api.sendMessage(dto)
        Unit
    }

    override suspend fun deleteMessage(id: String): AppResult<Unit> = safeCall {
        api.deleteMessage(id)
        dao.deleteById(id)
    }

    private inline fun <T> safeCall(block: () -> T): AppResult<T> =
        try {
            AppResult.Success(block())
        } catch (e: UnknownHostException) {
            AppResult.Failure.NoInternet
        } catch (e: SocketTimeoutException) {
            AppResult.Failure.Timeout
        } catch (e: HttpException) {
            val errorMsg = e.response()?.errorBody()?.string()?.replace("\"", "")
            AppResult.Failure.Unknown(errorMsg ?: "Server error: ${e.code()}")
        } catch (e: IOException) {
            AppResult.Failure.NoInternet
        } catch (e: Exception) {
            AppResult.Failure.Unknown(e.message)
        }
}
