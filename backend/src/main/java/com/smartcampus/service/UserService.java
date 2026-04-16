package com.smartcampus.service;

import com.smartcampus.entity.User;
import com.smartcampus.exception.ResourceNotFoundException;
import com.smartcampus.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + email));
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User updateUserRole(Long id, User.Role role) {
        User user = getUserById(id);
        user.setRole(role);
        return userRepository.save(user);
    }

    public User updatePreferences(boolean notifyOnBooking, boolean notifyOnTicket, boolean notifyOnComment) {
        User user = getCurrentUser();
        user.setNotifyOnBooking(notifyOnBooking);
        user.setNotifyOnTicket(notifyOnTicket);
        user.setNotifyOnComment(notifyOnComment);
        return userRepository.save(user);
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + email));
    }

    public User createDevUser(String email, String name, String role) {
        User user = User.builder()
                .email(email)
                .name(name)
                .role(User.Role.valueOf(role))
                .provider("dev")
                .build();
        return userRepository.save(user);
    }
}
