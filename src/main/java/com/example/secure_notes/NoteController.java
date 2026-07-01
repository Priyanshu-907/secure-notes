package com.example.secure_notes;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @GetMapping
    public List<Note> getNotes(Authentication authentication) {
        String email = authentication.getName();
        return noteService.getNotesByEmail(email);
    }

    @PostMapping
    public ResponseEntity<Note> createNote(@RequestBody Note note,
                                           Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.status(201).body(noteService.createNote(email, note));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNote(@PathVariable Long id) {
        return noteService.deleteNote(id) ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}