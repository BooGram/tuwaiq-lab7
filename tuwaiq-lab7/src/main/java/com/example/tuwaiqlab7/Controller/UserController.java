package com.example.tuwaiqlab7.Controller;

import com.example.tuwaiqlab7.Model.User;
import com.example.tuwaiqlab7.Service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/user")
@AllArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUsers() {
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user) {
        userService.addUser(user);
        return ResponseEntity.status(201).body("User added");
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @Valid @RequestBody User user) {
        boolean isUpdated = userService.updateUser(id, user);
        if (isUpdated) {
            return ResponseEntity.status(200).body("User updated successfully");
        }
        return ResponseEntity.status(404).body("User not found");
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        boolean isDeleted = userService.deleteUser(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body("User deleted successfully");
        }
        return ResponseEntity.status(404).body("User not found");
    }
    @GetMapping("/role/{role}")
    public ResponseEntity<?> getUsersByRole(@PathVariable String role) {
        ArrayList<User> found = userService.getUsersByRole(role);
        return ResponseEntity.status(200).body(found);
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<?> searchUsername(@PathVariable String keyword) {
        ArrayList<User> found = userService.searchByUsername(keyword);
        return ResponseEntity.status(200).body(found);
    }

    @PutMapping("/change-role/{id}/{newRole}")
    public ResponseEntity<?> changeUserRole(@PathVariable Integer id, @PathVariable String newRole) {
        boolean isUpdated = userService.changeRole(id, newRole);
        if (isUpdated) {
            return ResponseEntity.status(200).body("Role updated successfully");
        }
        return ResponseEntity.status(404).body("User not found");
    }

    @GetMapping("/count/{role}")
    public ResponseEntity<?> getUserCountByRole(@PathVariable String role) {
        int count = userService.countUsersByRole(role);
        return ResponseEntity.status(200).body("Total " + role + "s: " + count);
    }

}
