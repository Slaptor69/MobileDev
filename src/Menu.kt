// Состояния и команды терминала поверх Notebook/ConsoleUI
class Menu(
    private val ui: ConsoleUI,
    private val notebook: Notebook,
    private val df: DateFormatter
) {

    private enum class State { HOME, NEW_TEXT_NOTE, NEW_REMINDER_NOTE, EXIT }

    fun run() {
        var state = State.HOME
        while (state != State.EXIT) {
            state = when (state) {
                State.HOME -> home()
                State.NEW_TEXT_NOTE -> newTextNote()
                State.NEW_REMINDER_NOTE -> newReminderNote()
                State.EXIT -> State.EXIT
            }
        }
    }

    private fun home(): State {
        ui.showCanvas(notebook)
        val idx = ui.showMenuList(
            "Меню",
            listOf("Открыть по индексу", "Добавить текстовую", "Добавить напоминание", "Удалить по индексу", "Выход")
        )
        return when (idx) {
            0 -> { openNoteByIndex(); State.HOME }
            1 -> State.NEW_TEXT_NOTE
            2 -> State.NEW_REMINDER_NOTE
            3 -> { deleteByIndex(); State.HOME }
            4 -> State.EXIT
            else -> State.HOME
        }
    }

    private fun openNoteByIndex() {
        when (val r = ui.readInt("Индекс заметки (Enter — отмена): ")) {
            is InputResult.Ok -> {
                val i = r.value
                val note = notebook.all().getOrNull(i) ?: return
                when (note) {
                    is TextNote -> editText(note)
                    is ReminderNote -> editReminder(note)
                    else -> {}
                }
            }
            InputResult.Canceled -> return
        }
    }

    private fun deleteByIndex() {
        when (val r = ui.readInt("Индекс для удаления (Enter — отмена): ")) {
            is InputResult.Ok -> {
                val ok = notebook.remove(r.value)
                println(if (ok) "Удалено" else "Не найдено")
            }
            InputResult.Canceled -> println("Отменено")
        }
    }

    private fun newTextNote(): State {
        val title = when (val r = ui.readString("Заголовок (Enter — отмена): ")) {
            is InputResult.Ok -> r.value
            InputResult.Canceled -> { println("Отменено"); return State.HOME }
        }
        val text = when (val r = ui.readString("Текст (Enter — отмена): ")) {
            is InputResult.Ok -> r.value
            InputResult.Canceled -> { println("Отменено"); return State.HOME }
        }
        val store = Storage<TextNoteModel>()
        val now = System.currentTimeMillis()
        val model = TextNoteModel(title.ifBlank { "Без названия" }, text, now, now)
        store.add(model)
        notebook.add(TextNote(store, model, df))
        return State.HOME
    }

    private fun newReminderNote(): State {
        val text = when (val r = ui.readString("Текст напоминания (Enter — отмена): ")) {
            is InputResult.Ok -> r.value
            InputResult.Canceled -> { println("Отменено"); return State.HOME }
        }
        val store = Storage<ReminderNoteModel>()
        val now = System.currentTimeMillis()
        val model = ReminderNoteModel(text, false, now, now)
        store.add(model)
        notebook.add(ReminderNote(store, model, df))
        return State.HOME
    }

    private fun editText(note: TextNote) {
        while (true) {
            println(note.drawCanvas())
            val idx = ui.showMenuList("Текстовая заметка", listOf("Переименовать", "Изменить текст", "Назад"))
            when (idx) {
                0 -> when (val r = ui.readString("Новый заголовок (Enter — отмена): ")) {
                    is InputResult.Ok -> note.update(
                        note.data.copy(title = r.value, updatedAt = System.currentTimeMillis())
                    )
                    InputResult.Canceled -> {}
                }
                1 -> when (val r = ui.readString("Новый текст (Enter — отмена): ")) {
                    is InputResult.Ok -> note.update(
                        note.data.copy(text = r.value, updatedAt = System.currentTimeMillis())
                    )
                    InputResult.Canceled -> {}
                }
                else -> return
            }
        }
    }

    private fun editReminder(note: ReminderNote) {
        while (true) {
            println(note.drawCanvas())
            val idx = ui.showMenuList("Напоминание", listOf("Переключить статус", "Изменить текст", "Назад"))
            when (idx) {
                0 -> note.update(
                    note.data.copy(done = !note.data.done, updatedAt = System.currentTimeMillis())
                )
                1 -> when (val r = ui.readString("Новый текст (Enter — отмена): ")) {
                    is InputResult.Ok -> note.update(
                        note.data.copy(text = r.value, updatedAt = System.currentTimeMillis())
                    )
                    InputResult.Canceled -> {}
                }
                else -> return
            }
        }
    }
}