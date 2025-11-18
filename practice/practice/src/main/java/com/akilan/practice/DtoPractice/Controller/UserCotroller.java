package com.akilan.practice.DtoPractice.Controller;

import com.akilan.practice.DtoPractice.Exception.UserNotFoundException;
import com.akilan.practice.DtoPractice.Service.UserService;
import com.akilan.practice.DtoPractice.dtoRequest.UserRequesDto;
import com.akilan.practice.DtoPractice.dtoResponse.UserResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserCotroller {

    @Autowired
    UserService userService;

    @PostMapping("/add/user")
    public ResponseEntity<UserResponseDto> registerUser(@RequestParam("username") String username,
                                                        @RequestParam("password") String password){

        return ResponseEntity.ok( userService.addNewUser(new UserRequesDto(username,password)));
    }

    @GetMapping("/getUser-by/{id}")
    public ResponseEntity<UserResponseDto> getUserById(@PathVariable Long id) throws UserNotFoundException {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserResponseDto>> getAllUser(){
        return ResponseEntity.ok(userService.getAllUser());
    }
}
