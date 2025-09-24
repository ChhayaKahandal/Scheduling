package com.example.demo.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Users;






@Repository
public interface User extends JpaRepository<Users, Integer>{

}
