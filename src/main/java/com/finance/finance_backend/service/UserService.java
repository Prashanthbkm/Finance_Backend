package com.finance.finance_backend.service;



import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.finance.finance_backend.model.User;
import com.finance.finance_backend.repository.UserRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}