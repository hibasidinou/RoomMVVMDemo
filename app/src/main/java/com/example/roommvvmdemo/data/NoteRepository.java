package com.example.roommvvmdemo.data;
import android.app.Application;
import androidx.lifecycle.LiveData;
import com.example.roommvvmdemo.data.local.*;
import java.util.List;
import java.util.concurrent.*;

public class NoteRepository {
    private final NoteDao noteDao;
    private final LiveData<List<Note>> allNotes;
    private final ExecutorService executorService = Executors.newSingleThreadExecutor();

    public NoteRepository(Application application) {
        NoteDatabase db = NoteDatabase.getInstance(application);
        noteDao = db.noteDao();
        allNotes = noteDao.getAllNotes();
    }
    public void insert(Note note) { executorService.execute(() -> noteDao.insert(note)); }
    public void delete(Note note) { executorService.execute(() -> noteDao.delete(note)); }
    public void deleteAllNotes() { executorService.execute(noteDao::deleteAllNotes); }
    public LiveData<List<Note>> getAllNotes() { return allNotes; }
}