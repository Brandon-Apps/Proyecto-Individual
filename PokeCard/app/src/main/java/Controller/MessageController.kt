package Controller

import Data.MemoryDataManager
import Entity.Message
import android.content.Context
import cr.ac.utn.R

class MessageController(private val context: Context) {

    private val dataManager = MemoryDataManager.messageManager

    fun addMessage(message: Message) {
        try {
            dataManager.add(message)
        } catch (e: Exception) {
            throw Exception(context.getString(R.string.ErrorMSG))
        }
    }

    fun updateMessage(message: Message) {
        try {
            dataManager.update(message)
        } catch (e: Exception) {
            throw Exception(context.getString(R.string.ErrorMSG))
        }
    }

    fun getMessageById(id: String) = dataManager.getById(id)

    fun getAllMessages() = dataManager.getAll()
}
