package com.resumebuilder.resumebuilder.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.resumebuilder.resumebuilder.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findTopByOrderByIdDesc();
}