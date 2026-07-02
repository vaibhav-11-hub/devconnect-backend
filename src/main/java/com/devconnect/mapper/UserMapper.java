package com.devconnect.mapper;


import com.devconnect.dto.CreateUserDTO;
import com.devconnect.dto.UserDTO;
import com.devconnect.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDTO toDTO(User user){
        return UserDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .bio(user.getBio())
                .createdAt(user.getCreatedAt())
                .build();
    }

    public User toEntity(CreateUserDTO userDTO)
    {
        return User.builder()
                .username(userDTO.getUsername())
                .email(userDTO.getEmail())
                .bio(userDTO.getBio())
                .build();


    }
}
