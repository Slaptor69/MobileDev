// Заметка-напоминание со своим отображением
class ReminderNote(
    private val modelStorage: Storage<ReminderNoteModel>,
    model: ReminderNoteModel,
    private val df: DateFormatter
) : Note<ReminderNoteModel>(modelStorage, model) {

    override fun drawCanvas(): String = buildString {
        appendLine("— Напоминание —")
        appendLine("Статус: ${if (data.done) "сделано" else "не сделано"}")
        appendLine("Создано: ${df.format(data.createdAt)}")
        appendLine("Изменено: ${df.format(data.updatedAt)}")
        appendLine("Текст: ${data.text}")
    }
}