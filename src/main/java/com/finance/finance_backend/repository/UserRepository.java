package com.finance.finance_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.finance.finance_backend.model.User;


public interface UserRepository extends JpaRepository<User, Long> {
}