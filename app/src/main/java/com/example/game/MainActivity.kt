package com.example.game

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.GridLayout
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private var gameGrid: GridLayout? = null
    private val ROWS = 5
    private val COLS = 3
    private val colors = intArrayOf(Color.RED, Color.YELLOW, Color.GREEN)

    // Створюємо список, який заповнимо під час ініціалізації
    private val buttons = mutableListOf<Button>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Додав <GridLayout>, щоб студія точно знала тип
        gameGrid = findViewById<GridLayout>(R.id.gameGrid)

        initGame()
    }

    private fun initGame() {
        gameGrid?.removeAllViews()
        buttons.clear()

        // Вираховуємо ширину екрана, щоб квадрати були великими
        val displayMetrics = resources.displayMetrics
        val screenWidth = displayMetrics.widthPixels
        val buttonSize = (screenWidth / 3) - 20 // Ділимо на 3 колонки з відступами

        for (i in 0 until (ROWS * COLS)) {
            val btn = Button(this).apply {
                // Встановлюємо розмір динамічно
                layoutParams = GridLayout.LayoutParams().apply {
                    width = buttonSize
                    height = buttonSize
                    setMargins(5, 5, 5, 5)
                }

                val colorIndex = Random.nextInt(colors.size)
                setBackgroundColor(colors[colorIndex])
                tag = colorIndex

                // Додай текст для перевірки, якщо екран все ще чорний
                // text = colorIndex.toString()

                setOnClickListener {
                    changeColor(this)
                    checkWin()
                }
            }
            buttons.add(btn)
            gameGrid?.addView(btn)
        }
    }

    private fun changeColor(btn: Button) {
        // Дістаємо поточний індекс кольору, який ми зберегли в tag
        val currentIndex = btn.tag as Int
        // Обчислюємо наступний (0 -> 1, 1 -> 2, 2 -> 0)
        val nextIndex = (currentIndex + 1) % colors.size

        btn.setBackgroundColor(colors[nextIndex])
        btn.tag = nextIndex
    }

    private fun checkWin() {
        // Перевіряємо, чи всі кнопки мають такий самий колір (tag), як перша кнопка
        val firstTag = buttons[0].tag as Int
        val allMatch = buttons.all { it.tag == firstTag }

        if (allMatch) {
            showWinDialog()
        }
    }

    private fun showWinDialog() {
        AlertDialog.Builder(this)
            .setTitle("Restart")
            .setMessage("Вітаю! Усі квадрати одного кольору. Почати знову?")
            .setPositiveButton("Так") { _, _ -> initGame() }
            .setCancelable(false)
            .show()
    }
}