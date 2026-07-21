package com.restaurant.Security;

import com.restaurant.Security.DTO.LoginRequestDTO;
import com.restaurant.Security.DTO.RegisterRequestDTO;
import com.restaurant.Security.DTO.AuthResponseDTO;

public interface AuthService {

    AuthResponseDTO register(RegisterRequestDTO request);

    AuthResponseDTO login(LoginRequestDTO request);

}