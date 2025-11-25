package com.xoxo.sec18mathsgame

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text

class resultActivity : AppCompatActivity() {
    lateinit var result: TextView
    lateinit var again:Button
    lateinit var exit:Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        result=findViewById(R.id.textViewResult)
        again=findViewById(R.id.buttonAgain)
        exit=findViewById(R.id.buttonExit)

        val score=intent.getIntExtra("score",0)
        result.text="your Score is $score"

        again.setOnClickListener {
            val intent=Intent(this@resultActivity,MainActivity::class.java)
            startActivity(intent)
            finish()            //taki pura pg band hp jaye
        }

        exit.setOnClickListener {
            //cant use finish as it leads to mainactivity use intent
            val intent=Intent(Intent.ACTION_MAIN)
            intent.addCategory(Intent.CATEGORY_HOME)
            intent.flags=Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
        }
    }
}

/*
| Line                                     | Explanation                                                                                |
| ---------------------------------------- | ------------------------------------------------------------------------------------------ |
| `Intent(Intent.ACTION_MAIN)`             | Creates an intent to launch the main/home screen.                                          |
| `.addCategory(Intent.CATEGORY_HOME)`     | Specifies that the intent is for the **home screen** (just like pressing the home button). |
| `.flags = Intent.FLAG_ACTIVITY_NEW_TASK` | Ensures it opens as a **new task** (required when starting activities outside your app).   |
| `startActivity(intent)`                  | Launches the home screen, pushing your app to background.                                  |

 */