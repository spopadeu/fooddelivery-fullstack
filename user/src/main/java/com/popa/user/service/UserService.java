package com.popa.user.service;

import com.popa.user.dto.UserDTO;
import com.popa.user.entity.User;
import com.popa.user.mapper.UserMapper;
import com.popa.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;


    public List<User> findAll() {
        return userRepository.findAll();
    }

    public Optional<User> findById(Integer id) {
        return userRepository.findById(id);
    }

    public User newUser(UserDTO userDTO) {
        return userRepository.save(UserMapper.INSTANCE.mapUserDTOToUser(userDTO));

    }
}
