package com.gufy.ToDo.controllers;

import com.gufy.ToDo.model.ToDo;
import com.gufy.ToDo.services.AdminService;
import com.gufy.ToDo.services.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;


    @GetMapping("/todos")
    public ResponseEntity<?> getAllTodos(@RequestHeader("Authorization") String token){
        try{
            List<ToDo> todos = adminService.getAllTodos(token);
            return ResponseEntity.ok(todos);
        }
        catch (Exception e) {
           e.printStackTrace();
           return ResponseEntity.internalServerError().body("Admin Get All Todos Error!");
        }
    }

    @DeleteMapping("/todo/{id}")
    public ResponseEntity<?> deleteTodo(@RequestHeader("Authorization") String token, @PathVariable int id){
        try{
            String message = adminService.deleteTdo(token, id);
            return ResponseEntity.ok(message);
        }
        catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Admin Delete Todo Error!");
        }
    }
}
