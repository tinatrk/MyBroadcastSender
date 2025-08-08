package com.example.sendaction

import android.content.Intent
import android.os.Bundle
import android.os.Process
import android.util.Log
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.text.SimpleDateFormat
import java.util.Date

class MainActivity : AppCompatActivity() {
    private companion object {
        const val BROADCAST_ACTION = "com.example.mybroadcastreceiver.my_action"
        const val EXTRAS_KEY_DATA_ID = "actionId"
        const val TARGET_APP_PACKAGE_NAME = "com.example.mybroadcastreceiver"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<Button>(R.id.btn_send_action).setOnClickListener {
            sendMyBroadcast()
            Log.d(
                "BroadcastExample",
                "[process.id: ${Process.myPid()}] Another App -> Intent was sent!"
            )
        }
    }

    private fun sendMyBroadcast() {
        val intent = Intent(BROADCAST_ACTION).apply {
            setPackage(TARGET_APP_PACKAGE_NAME)
            putExtra(EXTRAS_KEY_DATA_ID, generateDataId())
        }
        sendBroadcast(intent)
    }

    private fun generateDataId(): String {
        val sdf = SimpleDateFormat("dd/M/yyyy hh:mm:ss")
        val currentDate = sdf.format(Date())
        return currentDate
    }
}