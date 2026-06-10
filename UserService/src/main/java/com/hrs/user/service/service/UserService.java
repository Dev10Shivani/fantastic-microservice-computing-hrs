package com.hrs.user.service.service;

import com.hrs.user.service.dto.userDto;
import com.hrs.user.service.entities.User;

import java.util.List;

public interface UserService {

    //create
    User saveUser(User user);

    //get all user
    List<User> getAllUsers();

    //get single user of given userId
    User getUser(String userId);

    //delete
    void removeUser(String userId);

    //update
    User updateUser(String userId, User user);

    User updateUserPatch(String userId, userDto user);

}
