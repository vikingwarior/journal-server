package com.harshParadkar.myJournal.entity;

import lombok.Data;
import org.bson.types.ObjectId;
import org.springframework.cglib.core.Local;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.time.LocalTime;

/*
* the @Document annotation is used to mark a Java class as a MongoDB document. This tells Spring Data that the class should be persisted to a MongoDB collection, similar to how @Entity works in JPA.
* */
@Data
@Document(collection = "journal_entries")
public class JournalEntry {
    @Id
    private ObjectId id;
    private LocalDateTime date;
    private String title;
    private String content;
}