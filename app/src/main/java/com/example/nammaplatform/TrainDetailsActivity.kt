package com.example.nammaplatform

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import java.util.Locale

class TrainDetailsActivity : AppCompatActivity() {

    private lateinit var textToSpeech: TextToSpeech
    private lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_train_details)

        val trainNameText =
            findViewById<TextView>(R.id.trainNameText)

        val liveStatusButton =
            findViewById<Button>(R.id.liveStatusButton)

        val helpButton =
            findViewById<Button>(R.id.helpButton)

        // Firebase

        database = FirebaseDatabase.getInstance().reference

        database.child("trains").child("12607")
            .get()
            .addOnSuccessListener {

                val trainName =
                    it.child("name").value.toString()

                val seats =
                    it.child("availableSeats").value.toString()

                val waiting =
                    it.child("waitingList").value.toString()

                val platform =
                    it.child("platform").value.toString()

                trainNameText.text = trainName

                liveStatusButton.setOnClickListener {

                    Toast.makeText(
                        this,
                        "Platform: $platform | Seats: $seats | Waiting: $waiting",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }

        // Kannada Voice

        textToSpeech = TextToSpeech(this) { status ->

            if (status == TextToSpeech.SUCCESS) {

                val result =
                    textToSpeech.setLanguage(Locale("kn", "IN"))

                if (result == TextToSpeech.LANG_MISSING_DATA ||
                    result == TextToSpeech.LANG_NOT_SUPPORTED
                ) {

                    Toast.makeText(
                        this,
                        "Kannada language not supported",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        helpButton.setOnClickListener {

            val message =
                "ಶತಾಬ್ದಿ ಎಕ್ಸ್‌ಪ್ರೆಸ್ ಪ್ಲಾಟ್‌ಫಾರ್ಮ್ 5ಕ್ಕೆ ಬರುತ್ತಿದೆ"

            textToSpeech.speak(
                message,
                TextToSpeech.QUEUE_FLUSH,
                null,
                "tts1"
            )

            Toast.makeText(
                this,
                "Voice announcement started",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun onDestroy() {
        super.onDestroy()

        textToSpeech.stop()
        textToSpeech.shutdown()
    }
}