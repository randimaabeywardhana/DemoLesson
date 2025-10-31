package com.example.demoLesson_Avtivity1.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demoLesson_Avtivity1.Model.user;

public interface UserRepository extends JpaRepository<user, Long>
{
    // Additional query methods can be defined here if needed

    @Query("SELECT u FROM user u WHERE u.email = ?1")
    Optional<user> findUserByEmail(String email);
}
