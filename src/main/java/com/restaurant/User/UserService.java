package com.restaurant.User;

import com.restaurant.User.DTO.UserRequestDTO;
import com.restaurant.User.DTO.UserResponseDTO;

import java.util.List;

public interface UserService {

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO getUserById(Long id);

    UserResponseDTO createUser(UserRequestDTO request);

    UserResponseDTO updateUser(Long id, UserRequestDTO request);

    void deleteUser(Long id);

}