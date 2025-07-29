package com.example.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.entities.Email;

public interface EmailDao extends JpaRepository<Email, Long> {

}
