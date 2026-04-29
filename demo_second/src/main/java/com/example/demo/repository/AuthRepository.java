package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.model.User;
import com.example.demo.request.LoginRequest;


@Repository
public interface AuthRepository extends JpaRepository<User, Long> {
    //Spring Dataが実装する独自クエリメソッド
    @Query(value = "SELECT name, password FROM users WHERE name = :name", nativeQuery = true)
    LoginRequest findByName(@Param("name") String name);

    @Query(value = "SELECT id, name, password, auth FROM users WHERE name = :name", nativeQuery = true)
    User findByUserData(@Param("name") String name);
}

