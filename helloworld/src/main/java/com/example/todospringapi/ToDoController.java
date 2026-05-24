package com.example.todospringapi;

import com.example.todospringapi.models.ToDo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/todo")
public class ToDoController {
    private final ToDoServices toDoServices;

    public ToDoController(ToDoServices toDoServices) {
        this.toDoServices = toDoServices;
    }

    @GetMapping("/name")
    String getToDo() {

        return "Divitharni hiiiiii";
    }
    @GetMapping("/{id}")
    ResponseEntity<ToDo> getToDowithID(@PathVariable int id)  {
        return new ResponseEntity<>(toDoServices.getTodo ((long) id), HttpStatus.OK); }

    @GetMapping
    String getToDowithIDparam(@RequestParam  int id) {
        return  "todo with id"+ id  ;
    }
    @PostMapping("/create")
    public ResponseEntity<ToDo> createToDo(@RequestBody ToDo toDo) {

        return new ResponseEntity<>(toDoServices.createTodo(toDo), HttpStatus.CREATED);
    }
    @PutMapping("/update/{id}")
    String updateToDo(@PathVariable int id)  {
        return  "updated hte id"+ id;
    }
    @DeleteMapping ("/delete/{id}")
    String deleteToDo(@PathVariable int id)  {
        return  "deleted the  id"+ id;
    }

}
