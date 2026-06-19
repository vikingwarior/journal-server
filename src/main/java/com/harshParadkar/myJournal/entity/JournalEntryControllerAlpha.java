package com.harshParadkar.myJournal.controller;

import com.harshParadkar.myJournal.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("journal-alpha")
public class JournalEntryControllerAlpha {
    private final Map<ObjectId, JournalEntry> entryMap = new HashMap<>();

    @GetMapping
    public Map<ObjectId, JournalEntry> getAll(){
        return entryMap;
    }

    @GetMapping("{id}")
    public JournalEntry getById(@PathVariable ObjectId id){
        return entryMap.get(id);

    }

    @PostMapping
    public boolean addEntry(@RequestBody JournalEntry newEntry){
        return true;
    }

    @PutMapping("{id}")
    public boolean editEntry(@PathVariable ObjectId id, @RequestBody JournalEntry updatedEntry){
        return true;
    }

    @DeleteMapping("{id}")
    public boolean deleteEntry(@PathVariable ObjectId id){
        return true;
    }
}