// База заметки с generic-моделью и встроенным хранилищем модели
abstract class Note<Data>(
    private val storage: Storage<Data>,
    initial: Data
) : CanvasUnit,idType   {

    override val id: String = java.util.UUID.randomUUID().toString()

    var data: Data = initial
        set(value) {
            field = value
            storage.setAll(listOf(value))
        }

    fun update(value: Data) { data = value }

    fun willRemove() { storage.clear() }
}