package com.xoxo.sec18mathsgame

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.color.utilities.Score
import java.util.Locale
import kotlin.random.Random

class GameActivity : AppCompatActivity() {
    lateinit var score:TextView
    lateinit var life:TextView
    lateinit var time:TextView

    lateinit var question:TextView
    lateinit var answer:TextView

    lateinit var ok:Button
    lateinit var next:Button

    var correctAns=0        //defining here so correctans can be access from anywhere
    var sc=0
    var lf=3
    var t=60

    //timer
    lateinit var timer:CountDownTimer   //CountDownTimer is an abstract class no direct obj but here no error ..but when we initialise it raise error
    private val startTimerInMills:Long=60000          //60sec
    var timeLeftInMiles:Long=startTimerInMills      //initially dono barabar
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_game)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        supportActionBar!!.title="Addition"

        score = findViewById(R.id.textView2)
        life = findViewById(R.id.textView4)
        time = findViewById(R.id.textView6)
        question = findViewById(R.id.textView)
        answer = findViewById(R.id.editTextAnswer)
        ok = findViewById(R.id.buttonOk)
        next = findViewById(R.id.buttonNext)

        //declaration completed
        gameContinue()


        next.setOnClickListener {
            answer.text=""              //dont know why
            pauseTimer()
            resetTimer()

            if(lf==0){
                Toast.makeText(applicationContext,"Game Over",Toast.LENGTH_LONG).show()
                val intent=Intent(this@GameActivity,resultActivity::class.java)
                intent.putExtra("score",sc)
                startActivity(intent)
                finish()

            }else{
                gameContinue()          //again this game

            }
        }
        ok.setOnClickListener {
            val input = answer.text.toString()
            if (input == "") {
                Toast.makeText(applicationContext, "answer plz", Toast.LENGTH_LONG).show()
            } else {
                //convert into int
                pauseTimer()
                val userAns = input.toInt()
                if (correctAns == userAns) {
                    question.setText("Congratulation")
                    // question.text="congs"         which one
                    sc += 10
                    score.text = sc.toString()

                } else {
                    question.setText("Sorry")
                    lf--
                    life.text = lf.toString()

                }

            }

        }

    }
    fun gameContinue(){
        val num1=Random.nextInt(0,100)
        val num2=Random.nextInt(0,100)

        question.text="$num1 + $num2"
         correctAns=num1+ num1
        StartTimer()

    }
    fun StartTimer(){
       timer =object :CountDownTimer(timeLeftInMiles,1000){        //CountDownTimer is abstract class so object is userd and apter that
           override fun onTick(millisUntilFinished: Long) {                 //body was mandatory and then nned to implement methods
                timeLeftInMiles=millisUntilFinished
               updateText()
           }

           override fun onFinish() {
               pauseTimer()
               resetTimer()
               updateText()
               question.text="Sorry time is up"
               lf--
               life.text=lf.toString()

           }


       }.start()
    }
    fun updateText(){                       // it's designed to convert the remaining milliseconds to seconds and display them in a TextView.
        var remainingTime=(timeLeftInMiles/100).toInt()      //Convert milliseconds to seconds
        time.text=String.format(Locale.getDefault(),"%02d",remainingTime)

            /*
            | Part                  | Meaning                                                           |
| --------------------- | ----------------------------------------------------------------- |
| `time.text`           | The `TextView` you're updating                                    |
| `String.format(...)`  | Formats a string using specified rules                            |
| `Locale.getDefault()` | Uses the user's default locale (e.g., for number/date formatting) |
| `"%02D"`              | Format specifier (⚠️ explanation below)                           |
| `remainingTime`       | The number you're formatting (likely an `Int` or `Long`)          |

             */
    }

    fun pauseTimer(){
        timer.cancel()
    }
    fun resetTimer(){
        timeLeftInMiles=startTimerInMills
        updateText()
    }
}