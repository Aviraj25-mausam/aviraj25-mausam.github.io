package io.github.aviraj25_mausam.twa

import android.app.Activity
import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView

/** Shown when the user drops the widget on the home screen: pick a city. */
class WidgetConfigActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setResult(RESULT_CANCELED)
        val id = intent?.extras?.getInt(AppWidgetManager.EXTRA_APPWIDGET_ID, AppWidgetManager.INVALID_APPWIDGET_ID)
            ?: AppWidgetManager.INVALID_APPWIDGET_ID
        if (id == AppWidgetManager.INVALID_APPWIDGET_ID) { finish(); return }
        title = "Choose city"
        val list = ListView(this)
        list.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, MausamWidget.CITIES.map { it.first })
        list.setOnItemClickListener { _, _, pos, _ ->
            getSharedPreferences(MausamWidget.PREFS, Context.MODE_PRIVATE).edit().putInt("city_$id", pos).apply()
            MausamWidget.refresh(this, AppWidgetManager.getInstance(this), intArrayOf(id))
            setResult(RESULT_OK, Intent().putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, id))
            finish()
        }
        setContentView(list)
    }
}
