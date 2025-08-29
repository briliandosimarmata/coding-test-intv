package org.example.codingtest.user.services;

import org.example.codingtest.user.dtos.UserDTO;
import org.example.codingtest.user.entities.User;
import org.example.codingtest.user.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public List<User> findByStatus(String status) {
        return userRepository.findByStatus(status);
    }

    public User create(UserDTO userDTO) {
        User user = new User();
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        user.setStatus(userDTO.getStatus());

        return userRepository.save(user);
    }

    public User update(String userId, UserDTO userDTO) {
        User user = userRepository.findById(userId)
                        .orElseThrow();

        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        user.setStatus(userDTO.getStatus());

        return userRepository.save(user);
    }
}
