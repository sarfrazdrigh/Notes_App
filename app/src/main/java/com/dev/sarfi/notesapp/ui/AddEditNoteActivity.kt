package com.dev.sarfi.notesapp.ui

import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.dev.sarfi.notesapp.R
import com.dev.sarfi.notesapp.model.Note
import com.dev.sarfi.notesapp.viewmodel.NoteViewModel
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton
import java.io.Serializable
import kotlin.random.Random

class AddEditNoteActivity : AppCompatActivity() {

    private lateinit var viewModel: NoteViewModel
    private lateinit var etTitle: EditText
    private lateinit var etContent: EditText
    private var existingNote: Note? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_edit_note)

        // Window insets handling for smooth immersive edge-to-edge look
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewModel = ViewModelProvider(this)[NoteViewModel::class.java]

        // UI Views Binding
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        etTitle = findViewById(R.id.etTitle)
        etContent = findViewById(R.id.etContent)
        val btnSave = findViewById<MaterialButton>(R.id.btnSave)
        val btnDelete = findViewById<ImageButton>(R.id.btnDelete)

        // Safe way to fetch Serializable data matching modern Android APIs
        existingNote = getSerializableExtraCompat(intent, "NOTE_KEY", Note::class.java)

        // If editing an existing note, populate fields and show delete button
        if (existingNote != null) {
            etTitle.setText(existingNote?.title)
            etContent.setText(existingNote?.content)
            btnDelete.visibility = View.VISIBLE
        } else {
            btnDelete.visibility = View.GONE
        }

        // MaterialToolbar native back navigation arrow handling
        toolbar.setNavigationOnClickListener {
            finish()
        }

        // Delete button click listener
        btnDelete.setOnClickListener {
            existingNote?.let {
                viewModel.delete(it)
                Toast.makeText(this, "Note Deleted", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        // Save button click listener
        btnSave.setOnClickListener {
            saveNote()
        }
    }

    private fun saveNote() {
        val title = etTitle.text.toString().trim()
        val content = etContent.text.toString().trim()

        if (title.isEmpty() && content.isEmpty()) {
            Toast.makeText(this, "Cannot save empty note", Toast.LENGTH_SHORT).show()
            return
        }

        val timestamp = System.currentTimeMillis()

        if (existingNote != null) {
            // Case 1: Updating the old note
            val updatedNote = existingNote!!.copy(
                title = title,
                content = content,
                timestamp = timestamp
            )
            viewModel.update(updatedNote)
            Toast.makeText(this, "Note Updated", Toast.LENGTH_SHORT).show()
        } else {
            // Case 2: Inserting a brand new note with a beautiful pastel background color
            val randomColor = getRandomPastelColor()
            val newNote = Note(
                title = title,
                content = content,
                timestamp = timestamp,
                color = randomColor
            )
            viewModel.insert(newNote)
            Toast.makeText(this, "Note Saved", Toast.LENGTH_SHORT).show()
        }

        finish() // Return to the dashboard list smoothly
    }

    // Modern UI unique soft pastel colors generator
    private fun getRandomPastelColor(): Int {
        val pastelColors = listOf(
            // --- Aapke Pehle Waale Colors ---
            Color.parseColor("#FFF9AA"), // Soft Yellow
            Color.parseColor("#D2EBD4"), // Soft Green
            Color.parseColor("#E8EAED"), // Light Gray
            Color.parseColor("#F28B82"), // Soft Red
            Color.parseColor("#FBBC04"), // Soft Orange
            Color.parseColor("#A7FFEB"), // Teal
            Color.parseColor("#CBF0F8"), // Soft Blue
            Color.parseColor("#D7AEFB"), // Soft Purple

            // --- Naye Ultra-Light Aesthetic Tints (New Additions) ---
            Color.parseColor("#FFF4E5"), // Soft Warm Peach
            Color.parseColor("#F1F8E9"), // Light Olive Mint
            Color.parseColor("#E0F7FA"), // Soft Cyan Glow
            Color.parseColor("#FCE4EC"), // Pale Rose Pink
            Color.parseColor("#E8EAF6"), // Light Indigo Tint
            Color.parseColor("#E0F2F1"), // Light Sage Teal
            Color.parseColor("#FFFDE7"), // Ultra Light Lemon
            Color.parseColor("#F3E5F5"), // Muted Orchid Lilac
            Color.parseColor("#EFEBE9"), // Light Cocoa Milk
            Color.parseColor("#F9FBE7"), // Soft Lime Cream
            Color.parseColor("#E0EEEE"), // Ice Blue Hint
            Color.parseColor("#FFF0F5")  // Lavender Blush
        )
        return pastelColors[Random.nextInt(pastelColors.size)]
    }

    /**
     * Backward-compatible helper function to get serializable extra securely across all Android SDK versions.
     */
    private fun <T : Serializable> getSerializableExtraCompat(intent: android.content.Intent, key: String, clazz: Class<T>): T? {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra(key, clazz)
        } else {
            @Suppress("UNCHECKED_CAST")
            intent.getSerializableExtra(key) as? T
        }
    }
}