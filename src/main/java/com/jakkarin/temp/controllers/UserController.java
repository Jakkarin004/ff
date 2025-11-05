package com.jakkarin.temp.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jakkarin.temp.dtos.UserDto;
import com.jakkarin.temp.models.UserModel;
import com.jakkarin.temp.repositories.UserRepository;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/users")
    public List<UserDto> getUsers() {
        return userRepository.getUsers().stream()
                .map(user -> new UserDto(user.getName(), user.getEmail()))
                .toList();
    }

    @GetMapping("/users/{id}")
    public UserDto getUserByID(@PathVariable String id) {
        return userRepository.getUsers().stream()
                .filter(user -> user.getId().equals(id))
                .map(user -> new UserDto(user.getName(), user.getEmail()))
                .findFirst()
                .orElse(null);
    }

    @PostMapping("/users")
    public String createUser(@RequestBody UserDto userDto) {
        userRepository.addUser(new UserModel(userDto.getName(), userDto.getEmail()));
        return "User created successfully";
    }

    @PutMapping("/users/{id}")
    public String updateUser(@PathVariable String id, @RequestBody UserDto userDto) {
        UserModel updatedUser = new UserModel(id, userDto.getName(), userDto.getEmail());
        userRepository.editUser(updatedUser);
        return "User created successfully";
    }

    @DeleteMapping("/users/{id}")
    public String deleteUser(@PathVariable String id) {
        UserModel userToDelete = userRepository.getUsers().stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (userToDelete != null) {
            userRepository.removeUser(userToDelete);
            return "User Deleted successfully";
        }
        return "User not found";
    }

}


