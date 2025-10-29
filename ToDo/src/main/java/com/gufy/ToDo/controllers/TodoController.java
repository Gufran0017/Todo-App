package com.gufy.ToDo.controllers;

import com.gufy.ToDo.model.ToDo;
import com.gufy.ToDo.services.TodoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService){
        this.todoService = todoService;
    }

    @PostMapping("/todo")
    public ResponseEntity<String> createTodo(@RequestHeader("Authorization") String token, @RequestBody ToDo todo){
        try {
            String message = todoService.addTodo(token, todo);
            return ResponseEntity.ok(message);
        }
        catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Create Todo server Error!");
        }
    }

    @GetMapping("/todos")
    public ResponseEntity<?> getUserTodos(@RequestHeader("Authorization")String token){
        try{
            List<ToDo> todos = todoService.getUserTodos(token);
            return ResponseEntity.ok(todos);
        }
        catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Get Todos server Error!");
        }
    }

    @PutMapping("/todo/{id}")
    public ResponseEntity<String> UpdateTodo(
            @RequestHeader("Authorization") String token,
            @PathVariable int id,
            @RequestBody ToDo todo){

        try{
            String message = todoService.updateTodo(token, id, todo);
            return ResponseEntity.ok(message);
        }
        catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Update Todo server Error!");
        }
    }

    @DeleteMapping("/todo/{id}")
    public ResponseEntity<String> deleteTodo(
            @RequestHeader("Authorization") String token,
            @PathVariable int id){
        try{
            String message = todoService.deleteTodo(token, id);
            return ResponseEntity.ok(message);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Delete Todo server Error!");
        }
    }

}
