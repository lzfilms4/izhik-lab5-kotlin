package com.example.izhik_lab5_kotlin

import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttonShowSimpleToast: Button = findViewById(R.id.buttonShowSimpleToast)
        val buttonShowToastWithImage: Button = findViewById(R.id.buttonShowToastWithImage)

        buttonShowSimpleToast.setOnClickListener {
            showSimpleToast()
        }

        buttonShowToastWithImage.setOnClickListener {
            showCenteredToast()
        }
    }

    private fun showSimpleToast() {
        Toast.makeText(applicationContext, getString(R.string.toast_message), Toast.LENGTH_SHORT)
            .apply {
                setGravity(Gravity.CENTER, 0, 0)
                show()
            }
    }

    @Suppress("DEPRECATION")
    private fun showCenteredToast() {
        val toastView = layoutInflater.inflate(R.layout.toast_layout, null)
        val toastImage: ImageView = toastView.findViewById(R.id.toastImageView)
        val toastText: TextView = toastView.findViewById(R.id.toastTextView)

        toastImage.setImageResource(R.drawable.ic_java_toast)
        toastText.text = getString(R.string.toast_message)

        Toast(applicationContext).apply {
            duration = Toast.LENGTH_LONG
            setGravity(Gravity.CENTER, 0, 0)
            view = toastView
            show()
        }
    }
}
