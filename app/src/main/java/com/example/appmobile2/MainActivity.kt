package com.example.appmobile2

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast

data class StudentGrade(
    val studentName: String,
    val subject: String,
    val grade: Double
)

class MainActivity : Activity() {
    private val studentGrades = mutableListOf<StudentGrade>()
    private lateinit var adapter: StudentAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val studentName = findViewById<EditText>(R.id.studentName)
        val subject = findViewById<EditText>(R.id.subject)
        val grade = findViewById<EditText>(R.id.grade)
        val addButton = findViewById<Button>(R.id.addButton)
        val studentList = findViewById<ListView>(R.id.studentList)

        adapter = StudentAdapter(this, studentGrades)
        studentList.adapter = adapter

        addButton.setOnClickListener {
            val name = studentName.text.toString().trim()
            val subjectName = subject.text.toString().trim()
            val gradeValue = grade.text.toString().toDoubleOrNull()

            if (name.isEmpty() || subjectName.isEmpty() || gradeValue == null) {
                Toast.makeText(
                    this,
                    "Please enter valid information",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                val student = StudentGrade(
                    name,
                    subjectName,
                    gradeValue
                )

                studentGrades.add(student)
                adapter.notifyDataSetChanged()

                studentName.text.clear()
                subject.text.clear()
                grade.text.clear()

                Toast.makeText(
                    this,
                    "Student added successfully",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}
