package Data

interface IDataManager<T> {

    fun add(entity: T)
    fun update(entity: T)
    fun remove(id: String)
    fun getAll(): List<T>
    fun getById(id: String): T?
}
