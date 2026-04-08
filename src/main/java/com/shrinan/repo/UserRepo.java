package com.shrinan.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shrinan.entity.User;

public interface UserRepo  extends JpaRepository<User, Integer>{

}
