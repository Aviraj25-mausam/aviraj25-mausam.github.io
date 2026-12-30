package io.github.aviraj25_mausam.twa

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.RemoteViews
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.concurrent.thread

class MausamWidget : AppWidgetProvider() {

    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        refresh(context, manager, ids)
    }

    companion object {
        const val PREFS = "mausam_widget"
        // The app URL opened when the widget is tapped. Change to your GitHub Pages address.
        const val APP_URL = "https://aviraj25-mausam.github.io/"

        val CITIES = listOf(
            Triple("Delhi", 28.6139, 77.2090), Triple("Mumbai", 19.0760, 72.8777),
            Triple("Bengaluru", 12.9716, 77.5946), Triple("Chennai", 13.0827, 80.2707),
            Triple("Kolkata", 22.5726, 88.3639), Triple("Hyderabad", 17.3850, 78.4867),
            Triple("Pune", 18.5204, 73.8567), Triple("Ahmedabad", 23.0225, 72.5714),
            Triple("Jaipur", 26.9124, 75.7873), Triple("Lucknow", 26.8467, 80.9462),
            Triple("Shimla", 31.1048, 77.1734), Triple("Kochi", 9.9312, 76.2673)
        )

        fun refreshAll(context: Context) {
            val m = AppWidgetManager.getInstance(context)
            val ids = m.getAppWidgetIds(ComponentName(context, MausamWidget::class.java))
            refresh(context, m, ids)
        }

        fun refresh(context: Context, manager: AppWidgetManager, ids: IntArray) {
            thread {
                for (id in ids) {
                    val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                    val idx = prefs.getInt("city_$id", 0).coerceIn(0, CITIES.lastIndex)
                    val (name, lat, lon) = CITIES[idx]
                    val views = RemoteViews(context.packageName, R.layout.widget_weather)
                    views.setTextViewText(R.id.w_city, name)
                    try {
                        val url = "https://api.open-meteo.com/v1/forecast?latitude=$lat&longitude=$lon" +
                            "&current=temperature_2m,apparent_temperature,weather_code,is_day" +
                            "&daily=temperature_2m_max,temperature_2m_min,precipitation_probability_max" +
                            "&timezone=Asia%2FKolkata&forecast_days=1"
                        val c = URL(url).openConnection() as HttpURLConnection
                        c.connectTimeout = 8000; c.readTimeout = 8000
                        val j = JSONObject(c.inputStream.bufferedReader().readText())
                        val cur = j.getJSONObject("current")
                        val d = j.getJSONObject("daily")
                        val code = cur.getInt("weather_code")
                        val day = cur.getInt("is_day") == 1
                        views.setTextViewText(R.id.w_temp, "${Math.round(cur.getDouble("temperature_2m"))}°")
                        views.setTextViewText(R.id.w_icon, icon(code, day))
                        views.setTextViewText(R.id.w_desc, desc(code))
                        views.setTextViewText(
                            R.id.w_range,
                            "H ${Math.round(d.getJSONArray("temperature_2m_max").getDouble(0))}°  " +
                                "L ${Math.round(d.getJSONArray("temperature_2m_min").getDouble(0))}°  " +
                                "☔ ${d.getJSONArray("precipitation_probability_max").optInt(0)}%"
                        )
                        views.setTextViewText(R.id.w_time, SimpleDateFormat("h:mm a", Locale.ENGLISH).format(Date()))
                    } catch (e: Exception) {
                        views.setTextViewText(R.id.w_desc, "No internet")
                        views.setTextViewText(R.id.w_temp, "--")
                    }
                    val open = PendingIntent.getActivity(
                        context, id, Intent(Intent.ACTION_VIEW, Uri.parse(APP_URL)),
                        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                    )
                    views.setOnClickPendingIntent(R.id.w_root, open)
                    manager.updateAppWidget(id, views)
                }
            }
        }

        fun icon(code: Int, day: Boolean) = when (code) {
            0 -> if (day) "☀️" else "🌙"
            1, 2 -> if (day) "🌤️" else "☁️"
            3 -> "☁️"
            45, 48 -> "🌫️"
            in 51..67, in 80..82 -> "🌧️"
            in 71..77, 85, 86 -> "❄️"
            95, 96, 99 -> "⛈️"
            else -> "🌡️"
        }

        fun desc(code: Int) = when (code) {
            0 -> "Clear"; 1, 2 -> "Partly cloudy"; 3 -> "Overcast"; 45, 48 -> "Fog"
            in 51..57 -> "Drizzle"; in 61..67, in 80..82 -> "Rain"
            in 71..77, 85, 86 -> "Snow"; 95, 96, 99 -> "Thunderstorm"; else -> "Weather"
        }
    }
}
