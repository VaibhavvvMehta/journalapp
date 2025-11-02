package com.example.firstproject.repository;
import com.example.firstproject.entity.User;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserRepository extends MongoRepository<User, ObjectId> {
    User findByUserName (String userName);

    void deleteByUserName(String name);
}
