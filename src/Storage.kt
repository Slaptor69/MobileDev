//эмуляция бд, работающее с дженериками
class Storage<T> {
    private val data = mutableListOf<T>()
    fun add(value: T) { data += value }
    fun remove(value: T): Boolean = data.remove(value)
    fun removeAt(index: Int): T = data.removeAt(index)
    fun clear() { data.clear() }
    fun getAll(): List<T> = data.toList()
    fun setAll(values: List<T>) { data.clear(); data.addAll(values) }
    operator fun get(index: Int): T = data[index]
    val size: Int get() = data.size
}