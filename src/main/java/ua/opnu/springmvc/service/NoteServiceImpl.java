package ua.opnu.springmvc.service;

import org.springframework.stereotype.Service;
import ua.opnu.springmvc.model.Note;
import java.util.*;

@Service
public class NoteServiceImpl implements NoteService {
    private final Map<Long, Note> notes = new HashMap<>();

    public NoteServiceImpl() {
        // Початкові дані
        add(new Note(0, "Shopping", "Buy some milk"));
        add(new Note(0, "Work", "Finish Spring MVC homework"));
    }

    @Override
    public List<Note> listAll() {
        return new ArrayList<>(notes.values());
    }

    @Override
    public Note add(Note note) {
        long id = notes.isEmpty() ? 1 : Collections.max(notes.keySet()) + 1;
        note.setId(id);
        notes.put(id, note);
        return note;
    }

    @Override
    public void deleteById(long id) {
        notes.remove(id);
    }

    @Override
    public void update(Note note) {
        notes.put(note.getId(), note);
    }

    @Override
    public Note getById(long id) {
        return notes.get(id);
    }
}
