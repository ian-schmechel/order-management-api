package com.ian.ordermanagement.service;

import com.ian.ordermanagement.dto.UserRequestDTO;
import com.ian.ordermanagement.dto.UserResponseDTO;
import com.ian.ordermanagement.entity.User;
import com.ian.ordermanagement.exception.EmailAlreadyExistsException;
import com.ian.ordermanagement.exception.UserNotFoundException;
import com.ian.ordermanagement.repository.UserRepository;
import com.ian.ordermanagement.security.SecurityUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponseDTO createUser(UserRequestDTO dto) {
        userRepository.findByEmail(dto.getEmail()).ifPresent(user -> {
            throw new EmailAlreadyExistsException("Email já cadastrado");
        });

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        User savedUser = userRepository.save(user);

        return new UserResponseDTO(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail()
        );
    }

    public User findEntityById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado"));
    }

    public User getLoggedUser() {
        String email = SecurityUtil.getLoggedUserEmail();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("Usuário autenticado não encontrado"));
    }
}