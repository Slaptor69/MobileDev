// Модель данных для заметки-списка дел
data class TodoNoteModel(
    var title: String,
    val items: MutableList<TodoItem> = mutableListOf()
)