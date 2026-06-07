package com.example.roommvvmdemo.ui;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.*;
import com.example.roommvvmdemo.R;
import com.example.roommvvmdemo.data.local.Note;
import com.example.roommvvmdemo.viewmodel.NoteViewModel;

public class MainActivity extends AppCompatActivity {
    private NoteViewModel noteViewModel;
    private EditText etTitle, etDescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etTitle = findViewById(R.id.etTitle);
        etDescription = findViewById(R.id.etDescription);
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        NoteAdapter adapter = new NoteAdapter();
        recyclerView.setAdapter(adapter);

        noteViewModel = new ViewModelProvider(this).get(NoteViewModel.class);
        noteViewModel.getAllNotes().observe(this, adapter::setNotes);

        findViewById(R.id.btnAdd).setOnClickListener(v -> saveNote());
        findViewById(R.id.btnDeleteAll).setOnClickListener(v -> noteViewModel.deleteAllNotes());
        adapter.setOnItemLongClickListener(noteViewModel::delete);
    }
    private void saveNote() {
        String t = etTitle.getText().toString().trim(), d = etDescription.getText().toString().trim();
        if (!t.isEmpty() && !d.isEmpty()) {
            noteViewModel.insert(new Note(t, d));
            etTitle.setText(""); etDescription.setText("");
        }
    }
}