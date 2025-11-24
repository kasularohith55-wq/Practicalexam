package com.example.practicalexam

import android.content.Intent
import android.graphics.drawable.AnimationDrawable
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.coordinatorlayout.widget.CoordinatorLayout
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {
    private var frameAnimation: AnimationDrawable? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.my_new_layout)

        val buttonWebsite = findViewById<Button?>(R.id.button_website)
        val buttonAnimation = findViewById<Button?>(R.id.button_animation)
        val buttonSnackbar = findViewById<Button?>(R.id.button_snackbar)
        val animationView = findViewById<ImageView?>(R.id.animation_view)
        val mainLayout = findViewById<CoordinatorLayout?>(R.id.main_layout)

        // --- Button 1: Open Ganpat University Website ---
        buttonWebsite.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                val url = "https://www.ganpatuniversity.ac.in/"
                val intent = Intent(Intent.ACTION_VIEW)
                intent.setData(Uri.parse(url))
                startActivity(intent)
            }
        })

        // --- Button 2: Perform Frame-by-Frame Animation ---
        buttonAnimation.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                animationView.setBackgroundResource(R.drawable.my_animation)
                frameAnimation = animationView.getBackground() as AnimationDrawable
                animationView.setVisibility(View.VISIBLE)

                if (frameAnimation!!.isRunning()) {
                    frameAnimation!!.stop()
                    buttonAnimation.setText("Start Animation")
                } else {
                    frameAnimation!!.start()
                    buttonAnimation.setText("Stop Animation")
                }
            }
        })

        // --- Button 3: Display "Hello, how are you?" in a Snackbar ---
        buttonSnackbar.setOnClickListener(object : View.OnClickListener {
            override fun onClick(v: View?) {
                Snackbar.make(mainLayout, "Hello, how are you?", Snackbar.LENGTH_LONG).show()
            }
        })
    }
}