package com.example.baguiowaterservices

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.google.android.material.bottomnavigation.BottomNavigationView

class UsageTrackerActivity : AppCompatActivity() {

    private lateinit var barChart: BarChart
    private lateinit var spinner: Spinner

    private val dailyLabels = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
    private val weeklyLabels = listOf("Week 1", "Week 2", "Week 3", "Week 4")
    private val monthlyLabels = listOf("Apr", "May", "Jun")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_usage_tracker)

        barChart = findViewById(R.id.barChart)
        spinner = findViewById(R.id.spinner)

        val options = arrayOf("Daily", "Weekly", "Monthly")
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, options).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                when (position) {
                    0 -> setBarChartData(getDailyData(), dailyLabels)
                    1 -> setBarChartData(getWeeklyData(), weeklyLabels)
                    2 -> setBarChartData(getMonthlyData(), monthlyLabels)
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        setBarChartData(getDailyData(), dailyLabels)

        // Bottom navigation setup (Updated to new IDs)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_nav)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_dashboard -> {
                    val intent = Intent(this, HomeActivity::class.java)
                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
                    startActivity(intent)
                    finish()
                    true
                }
                R.id.nav_home -> { // Maps to SettingsActivity (Placeholder)
                    startActivity(Intent(this, SettingsActivity::class.java))
                    true
                }
                R.id.nav_settings -> { // Maps to SettingsActivity
                    startActivity(Intent(this, SettingsActivity::class.java))
                    true
                }
                R.id.nav_chat -> { // Maps Chat (old profile action) to ProfileActivity
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                else -> false
            }
        }
    }

    private fun setBarChartData(entries: List<BarEntry>, labels: List<String>) {
        val dataSet = BarDataSet(entries, "Water Usage (Gallons)")
        val data = BarData(dataSet)
        barChart.data = data

        val xAxis = barChart.xAxis
        xAxis.valueFormatter = IndexAxisValueFormatter(labels)
        xAxis.granularity = 1f
        xAxis.position = XAxis.XAxisPosition.BOTTOM
        xAxis.setDrawLabels(true)
        xAxis.labelRotationAngle = -45f

        barChart.axisRight.isEnabled = false
        barChart.description.isEnabled = false

        barChart.invalidate()
    }

    private fun getDailyData(): List<BarEntry> {
        return listOf(
            BarEntry(0f, 10f),
            BarEntry(1f, 12f),
            BarEntry(2f, 8f),
            BarEntry(3f, 15f),
            BarEntry(4f, 9f),
            BarEntry(5f, 11f),
            BarEntry(6f, 13f)
        )
    }

    private fun getWeeklyData(): List<BarEntry> {
        return listOf(
            BarEntry(0f, 70f),
            BarEntry(1f, 65f),
            BarEntry(2f, 80f),
            BarEntry(3f, 75f)
        )
    }

    private fun getMonthlyData(): List<BarEntry> {
        return listOf(
            BarEntry(0f, 300f),
            BarEntry(1f, 320f),
            BarEntry(2f, 310f)
        )
    }
}