package Data

import Entity.Person
import Entity.Card
import Entity.Message

object MemoryDataManager {

    private val personList = mutableListOf<Person>()
    private val cardList = mutableListOf<Card>()
    private val messageList = mutableListOf<Message>()






    val personManager = object : IDataManager<Person> {
        override fun add(entity: Person) {
            personList.add(entity)
        }

        override fun update(entity: Person) {
            remove(entity.ID)
            add(entity)
        }

        override fun remove(id: String) {
            personList.removeIf { it.ID.trim() == id.trim() }
        }

        override fun getAll(): List<Person> = personList

        override fun getById(id: String): Person? =
            personList.firstOrNull { it.ID.trim() == id.trim() }

        fun getByFullName(fullName: String): Person? =
            personList.firstOrNull { it.FullName().trim() == fullName.trim() }
    }






    val cardManager = object : IDataManager<Card> {
        override fun add(entity: Card) {
            cardList.add(entity)
        }

        override fun update(entity: Card) {
            remove(entity.id)
            add(entity)
        }

        override fun remove(id: String) {
            cardList.removeIf { it.id.trim() == id.trim() }
        }

        override fun getAll(): List<Card> = cardList

        override fun getById(id: String): Card? =
            cardList.firstOrNull { it.id.trim() == id.trim() }
    }






    val messageManager = object : IDataManager<Message> {
        override fun add(entity: Message) {
            messageList.add(entity)
        }

        override fun update(entity: Message) {
            remove(entity.id)
            add(entity)
        }

        override fun remove(id: String) {
            messageList.removeIf { it.id.trim() == id.trim() }
        }

        override fun getAll(): List<Message> = messageList

        override fun getById(id: String): Message? =
            messageList.firstOrNull { it.id.trim() == id.trim() }
    }
}
