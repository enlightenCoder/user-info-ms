package com.codedecode.userInfo.controller;


import com.codedecode.userInfo.dto.UserDTO;
import com.codedecode.userInfo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {


    @Autowired
    UserService userService;


    @PostMapping("/addUser")
    public ResponseEntity<UserDTO> addUser(@RequestBody UserDTO userDTO){



        return ResponseEntity.ok(userService.addUserInDB(userDTO));
    }


    @GetMapping("/fetchUserById/{userId}")
    public ResponseEntity<UserDTO> fetchUserById(@PathVariable int userId){

        return ResponseEntity.ok(userService.fetchUserById(userId));
    }

}
