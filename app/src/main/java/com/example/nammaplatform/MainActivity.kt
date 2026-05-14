package com.example.nammaplatform

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val platformText =
            findViewById<TextView>(R.id.platformText)

        val fromStationInput =
            findViewById<AutoCompleteTextView>(R.id.fromStationInput)

        val toStationInput =
            findViewById<AutoCompleteTextView>(R.id.toStationInput)

        val dateButton =
            findViewById<Button>(R.id.dateButton)

        val searchButton =
            findViewById<Button>(R.id.searchButton)

        // Station List

        val stations = arrayOf(
            "Bengaluru",
            "Mysuru",
            "Mandya",
            "Hassan",
            "Mangaluru",
            "Hubballi",
            "Dharwad",
            "Belagavi",
            "Davangere",
            "Shivamogga",
            "Tumakuru",
            "Kolar",
            "Ballari",
            "Raichur"
        )

        // AutoComplete Adapter

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_dropdown_item_1line,
            stations
        )

        fromStationInput.setAdapter(adapter)
        toStationInput.setAdapter(adapter)

        // Show suggestions on click

        fromStationInput.setOnClickListener {
            fromStationInput.showDropDown()
        }

        toStationInput.setOnClickListener {
            toStationInput.showDropDown()
        }

        // Date Picker

        val calendar = Calendar.getInstance()

        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        dateButton.setOnClickListener {

            val datePickerDialog =
                DatePickerDialog(
                    this,
                    { _, selectedYear, selectedMonth, selectedDay ->

                        val finalDate =
                            "$selectedDay/${selectedMonth + 1}/$selectedYear"

                        dateButton.text = finalDate
                    },
                    year,
                    month,
                    day
                )

            datePickerDialog.show()
        }

        // Search Button

        searchButton.setOnClickListener {

            val fromStation =
                fromStationInput.text.toString()

            val toStation =
                toStationInput.text.toString()

            val selectedDate =
                dateButton.text.toString()

            platformText.text =
                "Train from $fromStation to $toStation"

            val intent =
                Intent(this, TrainListActivity::class.java)

            intent.putExtra("FROM", fromStation)
            intent.putExtra("TO", toStation)
            intent.putExtra("DATE", selectedDate)

            startActivity(intent)
        }
    }
}