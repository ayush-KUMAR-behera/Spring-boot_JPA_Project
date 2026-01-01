package com.ayush.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ayush.Entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{

}
