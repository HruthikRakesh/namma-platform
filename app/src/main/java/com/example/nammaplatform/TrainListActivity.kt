package com.example.nammaplatform

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class TrainListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_train_list)

        val routeText =
            findViewById<TextView>(R.id.routeText)

        val trainContainer =
            findViewById<LinearLayout>(R.id.trainContainer)

        val fromStation =
            intent.getStringExtra("FROM")

        val toStation =
            intent.getStringExtra("TO")

        val date =
            intent.getStringExtra("DATE")

        routeText.text =
            "From $fromStation to $toStation\nDate: $date"

        // Different trains for different stations

        val trains = when {

            fromStation == "Bengaluru" &&
                    toStation == "Mysuru" -> listOf(

                listOf("12627", "Karnataka Express", "Platform 2", "10:45 AM"),
                listOf("20607", "Vande Bharat Express", "Platform 4", "12:20 PM"),
                listOf("16215", "Chamundi Express", "Platform 1", "3:15 PM")
            )

            fromStation == "Mysuru" &&
                    toStation == "Bengaluru" -> listOf(

                listOf("12008", "Shatabdi Express", "Platform 3", "9:30 AM"),
                listOf("16535", "Gol Gumbaz Express", "Platform 2", "1:10 PM")
            )

            fromStation == "Hubballi" &&
                    toStation == "Mangaluru" -> listOf(

                listOf("17325", "Vishwamanava Express", "Platform 5", "6:40 AM"),
                listOf("16585", "West Coast Express", "Platform 1", "8:15 PM")
            )

            fromStation == "Tumakuru" &&
                    toStation == "Kolar" -> listOf(

                listOf("56213", "Passenger Special", "Platform 2", "11:00 AM"),
                listOf("16549", "Intercity Express", "Platform 1", "4:25 PM")
            )

            fromStation == "Kolar" &&
                    toStation == "Raichur" -> listOf(

                listOf("12079", "Jan Shatabdi", "Platform 1", "7:30 AM"),
                listOf("16591", "Express Special", "Platform 2", "2:15 PM"),
                listOf("12613", "Superfast Express", "Platform 4", "9:00 PM")
            )

            fromStation == "Belagavi" &&
                    toStation == "Hassan" -> listOf(

                listOf("12715", "Rani Chennamma Express", "Platform 3", "6:00 AM"),
                listOf("17392", "Hubballi Passenger", "Platform 1", "11:45 AM")
            )

            fromStation == "Davangere" &&
                    toStation == "Mangaluru" -> listOf(

                listOf("16512", "Karavali Express", "Platform 2", "5:20 AM"),
                listOf("12685", "SF Coastal Express", "Platform 4", "7:10 PM")
            )

            else -> listOf(

                listOf("12789", "Jan Shatabdi", "Platform 1", "7:30 AM"),
                listOf("16591", "Express Special", "Platform 2", "2:15 PM"),
                listOf("12613", "Superfast Express", "Platform 4", "9:00 PM")
            )
        }

        // Create cards dynamically

        for (train in trains) {

            val cardView = CardView(this)

            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )

            params.setMargins(0, 20, 0, 0)

            cardView.layoutParams = params
            cardView.radius = 20f
            cardView.cardElevation = 8f

            val layout = LinearLayout(this)

            layout.orientation = LinearLayout.VERTICAL
            layout.setPadding(40, 40, 40, 40)

            // Train Name + Number

            val trainName = TextView(this)

            trainName.text =
                "${train[0]} - ${train[1]}"

            trainName.textSize = 22f

            // Platform

            val platform = TextView(this)

            platform.text =
                train[2]

            // Departure Time

            val time = TextView(this)

            time.text =
                "Departure: ${train[3]}"

            layout.addView(trainName)
            layout.addView(platform)
            layout.addView(time)

            cardView.addView(layout)

            // Open Train Details Page

            cardView.setOnClickListener {

                val intent =
                    Intent(this, TrainDetailsActivity::class.java)

                intent.putExtra("TRAIN_NAME", train[1])

                startActivity(intent)
            }

            trainContainer.addView(cardView)
        }
    }
}