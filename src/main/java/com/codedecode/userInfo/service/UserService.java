package com.codedecode.userInfo.service;


import com.codedecode.userInfo.dto.UserDTO;
import com.codedecode.userInfo.entity.User;
import com.codedecode.userInfo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {


    @Autowired
    UserRepository userRepository;

    public UserDTO addUserInDB(UserDTO userDTO) {
        User user = userRepository.save(User.builder()
                .userName(userDTO.getUserName())
                .userPassword(userDTO.getUserPassword())
                .address(userDTO.getAddress())
                .city(userDTO.getCity())
                .build());

        return UserDTO.builder()
                .userId(user.getUserId())
                .userName(user.getUserName())
                .userPassword(user.getUserPassword())
                .address(user.getAddress())
                .city(user.getCity())
                .build();
    }

    public UserDTO fetchUserById(int userId) {
        User user = userRepository.findById(userId).orElse(null);

        if (user != null) {
            return UserDTO.builder()
                    .userId(user.getUserId())
                    .userName(user.getUserName())
                    .userPassword(user.getUserPassword())
                    .address(user.getAddress())
                    .city(user.getCity())
                    .build();
        }
        return null;
    }
}
