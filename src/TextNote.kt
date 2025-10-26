// Заметка с текстовой моделью и своим отображением
class TextNote(
    private val modelStorage: Storage<TextNoteModel>,
    model: TextNoteModel,
    private val df: DateFormatter
) : Note<TextNoteModel>(modelStorage, model) {

    override fun drawCanvas(): String = buildString {
        appendLine("— Текстовая заметка —")
        appendLine("Заголовок: ${data.title}")
        appendLine("Создано: ${df.format(data.createdAt)}")
        appendLine("Изменено: ${df.format(data.updatedAt)}")
        appendLine("Текст:")
        appendLine(data.text)
    }
}