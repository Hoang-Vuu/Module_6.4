package model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Notebook {
    private final ObservableList<Note> notes = FXCollections.observableArrayList();

    public void addNote(Note note) {
        notes.add(note);
    }

    public ObservableList<Note> getNotes() {
        return notes;
    }
}
