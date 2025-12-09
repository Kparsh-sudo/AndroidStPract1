package android.rusue.chotonovoe

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        var textView = findViewById<TextView>(R.id.textView)
        var editText : EditText = findViewById<EditText>(R.id.editTextText2)
        var imageButton: ImageButton = findViewById<ImageButton>(R.id.imageButton)
        imageButton.setOnClickListener {
            if (   editText.text.isEmpty()){
                textView.text = "Hello, friend!"
            }
            else{
                textView.text = "Hello, " + editText.text + "!"
            }

        }

    }
}