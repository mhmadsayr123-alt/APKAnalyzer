package com.example.apkanalyzer

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var resultText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        resultText = findViewById(R.id.result)

        findViewById<Button>(R.id.btnSelect).setOnClickListener {
            pickApk()
        }
    }

    private fun pickApk() {
        val intent = Intent(Intent.ACTION_GET_CONTENT)
        intent.type = "application/vnd.android.package-archive"
        startActivityForResult(intent, 100)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        if (requestCode == 100 && resultCode == Activity.RESULT_OK) {
            val uri = data?.data ?: return
            resultText.text = "تم اختيار ملف APK: $uri"
        }
    }
}
