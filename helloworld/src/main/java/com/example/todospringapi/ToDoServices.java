package com.example.todospringapi;

import com.example.todospringapi.models.ToDo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ToDoServices {

    @Autowired
    private ToDoRepository toDoRepository;

    public ToDo createTodo(ToDo todo){
        return toDoRepository.save(todo);
    }
    public ToDo getTodo(Long id){
        return toDoRepository.getReferenceById(id);

    }
}
