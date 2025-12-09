package android.rusue.chotonovoe

import android.os.Bundle
import android.view.View
import android.widget.Button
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
        var textViewNast = findViewById<TextView>(R.id.textView2)
        var nastrEdit = findViewById<EditText>(R.id.editTextText3)
        var cnfButton = findViewById<Button>(R.id.button)
        imageButton.setOnClickListener {
            if (   editText.text.isEmpty() || editText.text.toString().toLowerCase() == "your name") {
                textView.text = "Hello, friend!"
            }
            else{
                textView.text = "Hello, " + editText.text + "!"
            }
            editText.visibility = View.INVISIBLE
            textViewNast.visibility = View.VISIBLE
            nastrEdit.visibility = View.VISIBLE
            cnfButton.visibility = View.VISIBLE

        }
        cnfButton.setOnClickListener {
            when (nastrEdit.text.toString().toLowerCase()){
                "good" -> textViewNast.text = "Ну вот и хорошо"
                "bad" -> textViewNast.text = "Блин, жалко тебя"
                "idk" -> textViewNast.text = "Ну определись тогда"
                "normal" -> textViewNast.text = "Понял тебя, удачи"
                else -> textViewNast.text = "Я не понял что ты написал"
            }
        }

    }
}