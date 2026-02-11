package ua.opnu.springmvc.service;

import ua.opnu.springmvc.model.Note;
import java.util.List;


public interface NoteService {

    List<Note> listAll();

    Note add(Note note);

    void deleteById(long id);

    void update(Note note);

    Note getById(long id);
}