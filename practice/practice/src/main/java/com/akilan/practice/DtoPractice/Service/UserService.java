package com.akilan.practice.DtoPractice.Service;

import com.akilan.practice.DtoPractice.Exception.UserNotFoundException;
import com.akilan.practice.DtoPractice.Repo.UserRepository;
import com.akilan.practice.DtoPractice.dtoRequest.UserRequesDto;
import com.akilan.practice.DtoPractice.dtoResponse.UserResponseDto;
import com.akilan.practice.DtoPractice.model.UserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;


    public UserResponseDto addNewUser(UserRequesDto userRequesDto) {

        UserDetails user = new UserDetails();
        user.setUsername(userRequesDto.getUsername());
        user.setPassword(userRequesDto.getPassword());

        UserDetails savedUser = userRepository.save(user);

        return new UserResponseDto(savedUser.getId(),userRequesDto.getUsername());
    }


    public UserResponseDto getUserById(Long id) throws UserNotFoundException {

        UserResponseDto userResponseDto = new UserResponseDto();

        UserDetails user = userRepository.findById(id)
                    .orElseThrow(()-> new UserNotFoundException("User not found Exception.."));


        userResponseDto.setId(user.getId());
        userResponseDto.setUsername(user.getUsername());

        return userResponseDto;
    }

    public List<UserResponseDto> getAllUser(){

        List<UserDetails> userList = userRepository.findAll();

        List<UserResponseDto> userResponseDtoList = new ArrayList<>();

        for (UserDetails user : userList){
            userResponseDtoList.add(new UserResponseDto(user.getId(),user.getUsername()));
        }

        return userResponseDtoList;
    }

}
