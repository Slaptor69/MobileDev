// Модель данных для заметки-напоминания
data class ReminderNoteModel(
    var text: String,
    var done: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    var updatedAt: Long = createdAt
)