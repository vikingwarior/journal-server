package com.harshParadkar.myJournal.repository;

import com.harshParadkar.myJournal.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

/*
* An interface for various operations on a Mongo Database:
* Since it is a generic interface it takes 2 two template classes
* <Type, Unique Identifier>
* */
public interface JournalEntryRepository extends MongoRepository<JournalEntry, ObjectId> {
}