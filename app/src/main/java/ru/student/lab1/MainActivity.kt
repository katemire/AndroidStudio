package ru.student.lab1

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : Activity() {

    private val processor = LongestWordsProcessor()

    // Входные данные заданы в коде
    private val sourceText =
        "Функциональное программирование помогает разделять обработку данных " +
                "и интерфейс приложения. Алгоритмы должны быть понятными, " +
                "проверяемыми и повторно используемыми. Kotlin предоставляет " +
                "удобные средства для работы с коллекциями и текстом."

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputText = findViewById<EditText>(R.id.inputText)
        val processButton = findViewById<Button>(R.id.processButton)
        val resultText = findViewById<TextView>(R.id.resultText)

        inputText.setText(sourceText)

        processButton.setOnClickListener {
            val words = processor.findFiveLongestWords(inputText.text.toString())

            resultText.text = if (words.isEmpty()) {
                "Слова в тексте не найдены"
            } else {
                words.joinToString(separator = "\n")
            }
        }
    }
}
