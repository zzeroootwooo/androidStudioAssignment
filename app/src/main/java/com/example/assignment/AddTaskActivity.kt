package com.example.assignment

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class AddTaskActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_task)

        val editTask = findViewById<EditText>(R.id.editTask)
        val checkImportant = findViewById<CheckBox>(R.id.checkImportant)
        val btnSave = findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val task = editTask.text.toString()
            val isImportant = checkImportant.isChecked

            val message = if (isImportant) {
                "Save IMPORTANT task: $task?"
            } else {
                "Save task: $task?"
            }

            AlertDialog.Builder(this)
                .setTitle("Confirm")
                .setMessage(message)
                .setPositiveButton("Yes") { _, _ ->
                    // пока просто закрываем экран
                    finish()
                }
                .setNegativeButton("No", null)
                .show()
        }
    }
}