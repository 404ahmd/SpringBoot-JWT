package com.ahmadibrahim.spring_jwt.Repository;

import com.ahmadibrahim.spring_jwt.Model.User;
import lombok.extern.java.Log;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User>findByEmail(String email);
    Optional<User>findByUsername(String username);
}
