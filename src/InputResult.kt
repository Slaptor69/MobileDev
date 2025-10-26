// Результат чтения ввода: значение или отмена
sealed class InputResult<out T> {
    data class Ok<T>(val value: T) : InputResult<T>()
    object Canceled : InputResult<Nothing>()
}