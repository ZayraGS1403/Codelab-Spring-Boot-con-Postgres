package com.codelab.postgres.controller;

import com.codelab.postgres.dto.UserDTO;
import com.codelab.postgres.entity.User;
import com.codelab.postgres.exception.UserNotFoundException;
import com.codelab.postgres.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;


@RestController
@RequestMapping("/v1/user")
public class UserController {

    private final UserRepository userRepository;

    public UserController(@Autowired UserRepository UserRepository) {
        this.userRepository = UserRepository;
    }

    @PostMapping
    User createUser(@RequestBody UserDTO userDTO) {
        User user = new User(userDTO);
        return userRepository.save(user);
    }

    @GetMapping("/{id}")
    User findById(@PathVariable Long id) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isPresent())
            return optionalUser.get();
        else throw new UserNotFoundException();
    }

}

