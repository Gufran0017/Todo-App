package com.gufy.ToDo.repo;

import com.gufy.ToDo.model.ToDo;
import com.gufy.ToDo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TodoRepo extends JpaRepository<ToDo, Integer> {

    List<ToDo> findByUser(User user);
    Optional<ToDo> findById(Integer id);
}
