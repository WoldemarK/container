package org.example.localdevenvprofiel.controller;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.example.localdevenvprofiel.model.User;
import org.example.localdevenvprofiel.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(userRepository.findAll());
    }

    @GetMapping("/{user_Id}")
    public ResponseEntity<User> getUserById(@PathVariable Long user_Id) {
        Optional<User> user = userRepository.findById(user_Id);
        return user.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        return new ResponseEntity<>(userRepository.save(user), HttpStatus.CREATED);
    }

    @PutMapping("/{user_Id}")
    public ResponseEntity<User> updateUser(@PathVariable Long user_Id,
                                           @RequestBody User userDetails) {
        return userRepository.findById(user_Id)
                .map(user -> {
                    user.setName(userDetails.getName());
                    user.setEmail(userDetails.getEmail());
                    user.setAge(userDetails.getAge());
                    User updatedUser = userRepository.save(user);
                    return ResponseEntity.ok(updatedUser);
                }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{user_Id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long user_Id) {
        return userRepository.findById(user_Id)
                .map(user -> {
                    userRepository.deleteById(user_Id);
                    return ResponseEntity.ok().<Void>build();
                }).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
