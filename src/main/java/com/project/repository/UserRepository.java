package com.project.repository;

import com.project.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<Users,Integer> {
    //Queries
    Optional<Users> findByEmail(String email);
}
