// Простой форматтер дат (ISO-подобный)
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

class IsoDateFormatter(
    private val zone: ZoneId = ZoneId.systemDefault(),
    private val fmt: DateTimeFormatter =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
) : DateFormatter {
    override fun format(millis: Long): String =
        Instant.ofEpochMilli(millis).atZone(zone).format(fmt)
}