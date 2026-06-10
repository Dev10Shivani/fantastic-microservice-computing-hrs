package com.hrs.user.service.controller;

import com.hrs.user.service.dto.userDto;
import com.hrs.user.service.entities.User;
import com.hrs.user.service.service.Impl.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

//    @Autowired
    UserServiceImpl userService;

    UserController(UserServiceImpl userService){
        this.userService = userService;
    }

    //create
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user){
        User user1 = userService.saveUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(user1);
    }

    //get all users
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    //get single user
    @GetMapping("/{userId}")
    public ResponseEntity<User> getSingleUser(@PathVariable String userId) {
       User user = userService.getUser(userId);
        return ResponseEntity.ok(user);
    }


    @PutMapping("/{userId}") //update complete body - all data, if any field missing - data loss or null
    public ResponseEntity<User> updateUser(@PathVariable String userId, @RequestBody User user){
        User user1 = userService.updateUser(userId, user);
        return ResponseEntity.ok(user1);
    }

//    “PUT replaces the entire resource, while PATCH updates only specific fields.
//    PUT requires full object, whereas PATCH can work with partial data.”

    //*** Patch needs DTO to update single field.
    // *** If not use it fetches json as user entity complete object and may replace the values as null
    @PatchMapping("/{userId}")//able to update single field
    public ResponseEntity<User> updateUserPatch(@PathVariable String userId, @RequestBody userDto user){
        User user1 = userService.updateUserPatch(userId, user);
        return ResponseEntity.ok(user1);
    }

    @DeleteMapping("/{userId}")
    public void removeUser(@PathVariable String userId) {
        userService.removeUser(userId);
    }
}
