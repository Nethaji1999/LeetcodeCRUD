package com.example.LeetcodeCRUD.LeetController;

import com.example.LeetcodeCRUD.Service.UserService;
import com.example.LeetcodeCRUD.dto.UserRequestDTO;
import com.example.LeetcodeCRUD.entity.UserDB;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/leetcode/user")
public class UserController {

    UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }
    //ADMIN only
    @PostMapping("/create")
    private ResponseEntity<UserDB> createUser(@Valid @RequestBody UserRequestDTO userDTO){
        return new ResponseEntity<>(userService.createUser(userDTO), HttpStatus.CREATED);
    }


}
