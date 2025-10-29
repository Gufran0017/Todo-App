package com.gufy.ToDo.services;

import com.gufy.ToDo.model.ToDo;
import com.gufy.ToDo.model.User;
import com.gufy.ToDo.repo.TodoRepo;
import com.gufy.ToDo.repo.UserRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {

    private final TodoRepo todoRepo;
    private final UserRepo userRepo;
    private final JwtService jwtService;

    public TodoService(TodoRepo todoRepo, UserRepo userRepo, JwtService jwtService){
        this.todoRepo = todoRepo;
        this.userRepo = userRepo;
        this.jwtService = jwtService;
    }

//    Adding todo
    public String addTodo(String token, ToDo todo) {
        String email = jwtService.extractEmail(token.substring(7));

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        todo.setUser(user);
        todoRepo.save(todo);
        return "Todo added successfully!";
    }

//    Fetching todos
    public List<ToDo> getUserTodos(String token) {
        String email = jwtService.extractEmail(token.substring(7));

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        return todoRepo.findByUser(user);
    }

//    Updating todo
    public String updateTodo(String token, int id, ToDo todo) {
        String email = jwtService.extractEmail(token.substring(7));

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        ToDo existingTodo = todoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        if (!existingTodo.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized! You can only edit your own todos.");
        }

        existingTodo.setTitle(todo.getTitle());
        existingTodo.setDescription(todo.getDescription());
        existingTodo.setCompleted(todo.isCompleted());

        todoRepo.save(existingTodo);
        return "Todo updated successfully";
    }

    public String deleteTodo(String token, int id) {
        String email = jwtService.extractEmail(token.substring(7));

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        ToDo todo = todoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        if(!todo.getUser().getId().equals(user.getId())){
            throw new RuntimeException("Unauthorized! You can only delete your own todos.");
        }

        todoRepo.delete(todo);

        return "Todo deleted successfully!";
    }
}
