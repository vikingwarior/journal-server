package com.harshParadkar.myJournal.controller;

import com.harshParadkar.myJournal.entity.JournalEntry;
import com.harshParadkar.myJournal.service.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("journal")
public class JournalEntryController {
    @Autowired
    private JournalEntryService journalEntryService;

    @GetMapping
    public ResponseEntity<List<JournalEntry>> getAll() {
        try {
            return ResponseEntity.ok(journalEntryService.getAll());
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("{id}")
    public ResponseEntity<JournalEntry> getById(@PathVariable ObjectId id){
        Optional<JournalEntry> entry = journalEntryService.getById(id);
        if(entry.isPresent()){
            return ResponseEntity.ok(entry.get());
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public boolean addEntry(@RequestBody JournalEntry newEntry){
        newEntry.setDate(LocalDateTime.now());
        journalEntryService.saveEntry(newEntry);
        return true;
    }

    @PutMapping("{id}")
    public ResponseEntity<JournalEntry> editEntry(@PathVariable ObjectId id, @RequestBody JournalEntry updatedEntry){
        JournalEntry oldEntry = journalEntryService.getById(id).orElse(null);

        if(oldEntry == null) return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        oldEntry.setTitle(updatedEntry.getTitle() != null ? updatedEntry.getTitle() : oldEntry.getTitle());
        oldEntry.setContent(updatedEntry.getContent() != null ? updatedEntry.getContent() : oldEntry.getContent());

        journalEntryService.saveEntry(oldEntry);
        return new ResponseEntity<>(oldEntry, HttpStatus.OK);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteEntry(@PathVariable ObjectId id){
        try{
             journalEntryService.getById(id).orElseThrow(() -> new Exception("Entry not found"));
        } catch (Exception e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }

        try {
            journalEntryService.deleteById(id);
            return new ResponseEntity<>("Entry deleted successfully",
                    HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>("Failed to delete entry", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}