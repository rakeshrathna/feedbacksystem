package com.example.feedback.repository;

import com.example.feedback.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User, Long> {}
