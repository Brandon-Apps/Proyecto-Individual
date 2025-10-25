package Controller

import Data.MemoryDataManager
import Entity.Person
import android.content.Context
import cr.ac.utn.R

class PersonController(private val context: Context) {

    private val dataManager = MemoryDataManager.personManager

    fun addPerson(person: Person) {
        try {
            dataManager.add(person)
        } catch (e: Exception) {
            throw Exception(context.getString(R.string.ErrorMSG))
        }
    }

    fun updatePerson(person: Person) {
        try {
            dataManager.update(person)
        } catch (e: Exception) {
            throw Exception(context.getString(R.string.ErrorMSG))
        }
    }

    fun getPersonById(id: String) = dataManager.getById(id)

    fun getAllPeople() = dataManager.getAll()
}
