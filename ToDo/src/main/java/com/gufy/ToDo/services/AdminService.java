package com.gufy.ToDo.services;

import com.gufy.ToDo.model.ToDo;
import com.gufy.ToDo.model.User;
import com.gufy.ToDo.repo.TodoRepo;
import com.gufy.ToDo.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    @Autowired
    private TodoRepo todoRepo;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserRepo userRepo;

    public List<ToDo> getAllTodos(String token) {
        String email = jwtService.extractEmail(token.substring(7));

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String role = user.getRole();

        System.out.println(role);
        if(!"ADMIN".equals(role)){
            throw new RuntimeException("Access denied: Only admin can view all todos");
        }
        return todoRepo.findAll();
    }

    public String deleteTdo(String token, int id) {
        String email = jwtService.extractEmail(token.substring(7));

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String role = user.getRole();

        if(!"ADMIN".equals(role)){
            throw new RuntimeException("Access denied: Only admin can delete any todos");
        }
        ToDo todo = todoRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));

        todoRepo.delete(todo);
        return "Todo deleted successfully by Admin!";
    }
}
