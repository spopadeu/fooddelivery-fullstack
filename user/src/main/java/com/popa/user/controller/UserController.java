package com.popa.user.controller;

import com.popa.user.dto.UserDTO;
import com.popa.user.entity.User;
import com.popa.user.mapper.UserMapper;
import com.popa.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("fetchAll")
    public ResponseEntity<List<UserDTO>> findAll() {
        List<User> users = userService.findAll();
        return new ResponseEntity<>(users.stream()
                .map(UserMapper.INSTANCE::mapUserToUserDTO).toList(), HttpStatus.OK);
    }

    @GetMapping("findById/{id}")
    public ResponseEntity<UserDTO> findById(@PathVariable Integer id) {
        Optional<User> user = userService.findById(id);
        if(user.isPresent()) {
            return new ResponseEntity<>(UserMapper.INSTANCE
                    .mapUserToUserDTO(user.get()), HttpStatus.OK);
        }
        return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
    }

    @PostMapping("addUser")
    public ResponseEntity<UserDTO> addUser(@RequestBody UserDTO userDTO) {
        User newUser = userService.newUser(userDTO);
        return new ResponseEntity<>(UserMapper.INSTANCE
                .mapUserToUserDTO(newUser), HttpStatus.CREATED);
    }

}
