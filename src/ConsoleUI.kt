// меню, рендер Canvas, чтение строк и чисел
class ConsoleUI(
    private val cancelToken: String = "" // пустой ввод = отмена
) {
    fun showMenuList(title: String, options: List<String>): Int {
        println()
        println(title)
        options.forEachIndexed { i, s -> println("${i + 1}. $s") }
        print("Выбор: ")
        val v = readLine()?.trim()?.toIntOrNull() ?: -1
        return v - 1
    }

    fun showCanvas(unit: CanvasUnit) {
        println()
        println(unit.drawCanvas())
    }

    fun readString(message: String = "Введите строковое значение: "): InputResult<String> {
        print(message)
        val raw = readLine()
        if (raw == null) return InputResult.Canceled
        val s = raw.trim()
        return if (s == cancelToken) InputResult.Canceled else InputResult.Ok(s)
    }

    fun readInt(message: String = "Введите целочисленное значение: "): InputResult<Int> {
        print(message)
        val raw = readLine() ?: return InputResult.Canceled
        val s = raw.trim()
        if (s == cancelToken) return InputResult.Canceled
        val v = s.toIntOrNull() ?: return InputResult.Canceled
        return InputResult.Ok(v)
    }
}