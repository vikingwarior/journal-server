package com.harshParadkar.myJournal.service;

import com.harshParadkar.myJournal.entity.JournalEntry;
import com.harshParadkar.myJournal.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

// Best Practice : controller --calls--> Service --calls--> Repository
@Component
public class JournalEntryService {

    /*
    * JournalEntryRepository is an interface and not a bean.
    * But the @Autowired will indicate that Spring should create an
    * implementation at the runtime that can be consumed.
    * */
    @Autowired
    private JournalEntryRepository journalEntryRepository;

    public void saveEntry(JournalEntry entry){
        journalEntryRepository.save(entry);
    }

    public List<JournalEntry> getAll(){
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> getById(ObjectId id){
        return journalEntryRepository.findById(id);
    }

    public void deleteById(ObjectId id){
        journalEntryRepository.deleteById(id);
    }

}