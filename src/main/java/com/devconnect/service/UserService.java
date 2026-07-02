package com.devconnect.service;


import com.devconnect.dto.CreateUserDTO;
import com.devconnect.dto.UserDTO;
import com.devconnect.entity.User;
import com.devconnect.exception.ResourceNotFoundException;
import com.devconnect.mapper.UserMapper;
import com.devconnect.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {


    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public List<UserDTO> getAllUsers(){
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDTO)
                .toList();
    }

    public UserDTO getUserByID(Long id){
        User user= userRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("user not found with id:"+ id));
                   return userMapper.toDTO(user);
    }

    public UserDTO createUser(CreateUserDTO dto){
        User user=userMapper.toEntity(dto);
        User saved =userRepository.save(user);
        return userMapper.toDTO(saved);
    }
}
