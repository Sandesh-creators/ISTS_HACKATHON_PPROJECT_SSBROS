package com.inclusivelearning
import android.os.Bundle import androidx.appcompat.app.AppCompatActivity import android.widget.TextView import android.widget.LinearLayout import android.view.Gravity import android.graphics.Color
class MainActivity : AppCompatActivity() { override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState)
    val layout = LinearLayout(this)
    layout.orientation = LinearLayout.VERTICAL
    layout.gravity = Gravity.CENTER
    layout.setBackgroundColor(Color.parseColor("#FFF5F5F0"))
    
    val title = TextView(this)
    title.text = "Inclusive Learning Platform"
    title.setTextSize(24f)
    title.setTextColor(Color.parseColor("#FF3B82F6"))
    title.gravity = Gravity.CENTER
    
    val subtitle = TextView(this)
    subtitle.text = "Accessible learning for everyone"
    subtitle.setTextSize(18f)
    subtitle.setTextColor(Color.parseColor("#FF4B5563"))
    subtitle.gravity = Gravity.CENTER
    
    layout.addView(title)
    layout.addView(subtitle)
    
    setContentView(layout)
}
}
