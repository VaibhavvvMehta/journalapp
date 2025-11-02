package com.example.firstproject.repository;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalEntryRepository extends MongoRepository<com.example.firstproject.entity.JournalEntry, ObjectId> {

}
