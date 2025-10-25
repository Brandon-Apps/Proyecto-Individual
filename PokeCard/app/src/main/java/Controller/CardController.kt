package Controller

import Data.MemoryDataManager
import Entity.Card
import android.content.Context
import cr.ac.utn.R

class CardController(private val context: Context) {

    private val dataManager = MemoryDataManager.cardManager

    fun addCard(card: Card) {
        try {
            dataManager.add(card)
        } catch (e: Exception) {
            throw Exception(context.getString(R.string.ErrorMSG))
        }
    }

    fun updateCard(card: Card) {
        try {
            dataManager.update(card)
        } catch (e: Exception) {
            throw Exception(context.getString(R.string.ErrorMSG))
        }
    }

    fun getCardById(id: String) = dataManager.getById(id)

    fun getAllCards() = dataManager.getAll()
}
