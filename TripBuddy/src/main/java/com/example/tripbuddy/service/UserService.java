package com.example.tripbuddy.service;

import com.example.tripbuddy.entity.UserEntity;
import com.example.tripbuddy.model.UserRequest;
import com.example.tripbuddy.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {


    @Autowired
    UserRepository userRepository;

    public void addUser(UserRequest userRequest){
        UserEntity userEntity = UserEntity.builder()
                                           .userName(userRequest.getUserName())
                                            .emailId(userRequest.getEmailId())
                                            .phoneNumber(userRequest.getPhoneNumber())
                                           .build();
       userRepository.save(userEntity);
    }

}
