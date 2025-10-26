// Таблица заметок: хранит и рисует все заметки
class Notebook(
    private val df: DateFormatter,
    private val textStore: Storage<TextNoteModel> = Storage(),
    private val reminderStore: Storage<ReminderNoteModel> = Storage()
) : CanvasUnit {

    private val notes = mutableListOf<Note<*>>()

    init {
        textStore.getAll().forEach { notes += TextNote(textStore, it, df) }
        reminderStore.getAll().forEach { notes += ReminderNote(reminderStore, it, df) }
    }

    fun add(note: Note<*>) { notes += note }

    fun remove(at: Int): Boolean {
        if (at !in notes.indices) return false
        val n = notes.removeAt(at)
        n.willRemove()
        return true
    }

    fun all(): List<Note<*>> = notes.toList()

    override fun drawCanvas(): String = buildString {
        appendLine("==== Список заметок ====")
        if (notes.isEmpty()) appendLine("(пусто)")
        notes.forEachIndexed { i, n ->
            val line = when (n) {
                is TextNote -> "[$i] Text: ${n.data.title} • ${df.format(n.data.updatedAt)}"
                is ReminderNote -> "[$i] Rem: ${n.data.text.take(24)} (${if (n.data.done) "✓" else "·"}) • ${df.format(n.data.updatedAt)}"
                else -> "[$i] Note"
            }
            appendLine(line)
        }
    }
}