package com.example.demo.Repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.User;
import java.util.List;
import java.util.Optional;


public interface UserRepository extends JpaRepository<User,UUID> {
    Optional<User> findByGithubId(long githubId);

    





}
