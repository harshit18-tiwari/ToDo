package com.example.todo.repository;

import com.example.todo.model.ToDoModel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ToDoRepo extends MongoRepository<ToDoModel, String> {

    List<ToDoModel> findByUserId(String userId);
}
