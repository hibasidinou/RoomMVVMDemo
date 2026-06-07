package com.example.roommvvmdemo.data.local;
import androidx.lifecycle.LiveData;
import androidx.room.*;
import java.util.List;

@Dao
public interface NoteDao {
    @Insert
    void insert(Note note);
    @Delete
    void delete(Note note);
    @Query("DELETE FROM notes_table")
    void deleteAllNotes();
    @Query("SELECT * FROM notes_table ORDER BY id DESC")
    LiveData<List<Note>> getAllNotes();
}