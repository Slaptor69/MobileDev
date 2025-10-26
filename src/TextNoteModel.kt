// Модель данных для текстовой заметки
data class TextNoteModel(
    var title: String,
    var text: String,
    val createdAt: Long = System.currentTimeMillis(),
    var updatedAt: Long = createdAt
)
