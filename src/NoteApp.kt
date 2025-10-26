// Точка сборки приложения и запуск
object NoteApp {
    @JvmStatic
    fun main(args: Array<String>) {
        val ui = ConsoleUI()
        val df = IsoDateFormatter()
        val notebook = Notebook(df)
        val menu = Menu(ui, notebook, df)
        menu.run()
        println("Пока!")
    }
}