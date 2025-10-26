//список дел
class TodoNote(
    private val modelStorage: Storage<TodoNoteModel>,
    model: TodoNoteModel
) : Note<TodoNoteModel>(modelStorage, model) {

    override fun drawCanvas(): String = buildString {
        val done = data.items.count { it.done }
        appendLine("— Список дел —")
        appendLine("Заголовок: ${data.title}")
        appendLine("Готово: $done/${data.items.size}")
        data.items.forEachIndexed { i, it ->
            val mark = if (it.done) "[x]" else "[ ]"
            appendLine("${i + 1}. $mark ${it.text}")
        }
    }
}