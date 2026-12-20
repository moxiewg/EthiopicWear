package app.ethiopic.wear

import androidx.wear.watchface.complications.data.ComplicationData
import androidx.wear.watchface.complications.data.ComplicationType
import androidx.wear.watchface.complications.data.LongTextComplicationData
import androidx.wear.watchface.complications.data.PlainComplicationText
import androidx.wear.watchface.complications.data.ShortTextComplicationData
import androidx.wear.watchface.complications.datasource.ComplicationRequest
import androidx.wear.watchface.complications.datasource.SuspendingComplicationDataSourceService
import java.time.LocalDate

/**
 * Watch face complication with today's Ethiopian date.
 * Short text: day in Geez numerals with the month as title (፲፩ / ታኅሣሥ).
 * Long text: weekday, month and day, with the year as title.
 */
class DateComplicationService : SuspendingComplicationDataSourceService() {

    override fun getPreviewData(type: ComplicationType): ComplicationData? =
        build(type, Ethiopic.EthDate(2019, 4, 11))

    override suspend fun onComplicationRequest(request: ComplicationRequest): ComplicationData? =
        build(request.complicationType, Ethiopic.fromGregorian(LocalDate.now()))

    private fun build(type: ComplicationType, d: Ethiopic.EthDate): ComplicationData? {
        val day = Ethiopic.geez(d.day)
        val month = Ethiopic.MONTHS[d.month - 1]
        val weekday = Ethiopic.WEEKDAYS_LONG[Ethiopic.weekday(d.year, d.month, d.day)]
        val year = Ethiopic.geez(d.year)
        val description = PlainComplicationText.Builder("Ethiopian date: $weekday $month $day $year").build()

        return when (type) {
            ComplicationType.SHORT_TEXT -> ShortTextComplicationData.Builder(
                text = PlainComplicationText.Builder(day).build(),
                contentDescription = description,
            )
                .setTitle(PlainComplicationText.Builder(month).build())
                .build()

            ComplicationType.LONG_TEXT -> LongTextComplicationData.Builder(
                text = PlainComplicationText.Builder("$weekday $month $day").build(),
                contentDescription = description,
            )
                .setTitle(PlainComplicationText.Builder(year).build())
                .build()

            else -> null
        }
    }
}
