package com.library.management.service;

import com.library.management.entity.User;
import com.library.management.enums.Role;
import com.library.management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<User> getMembers() {
        return userRepository.findByRole(Role.MEMBER);
    }

    public List<User> getLibrarians() {
        return userRepository.findByRole(Role.LIBRARIAN);
    }
}