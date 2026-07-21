package com.restaurant.Security;

import com.restaurant.Security.DTO.AuthResponseDTO;
import com.restaurant.Security.DTO.LoginRequestDTO;
import com.restaurant.Security.DTO.RegisterRequestDTO;
import com.restaurant.User.User;
import com.restaurant.User.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {


    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;



    @Override
    public AuthResponseDTO register(RegisterRequestDTO request) {


        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );


        user.setRole(
                request.getRole() == null ?
                        "USER" :
                        request.getRole()
        );


        userRepository.save(user);


        String token = jwtService.generateToken(user);


        return new AuthResponseDTO(token);

    }





    @Override
    public AuthResponseDTO login(LoginRequestDTO request) {


        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );


        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow();


        String token = jwtService.generateToken(user);


        return new AuthResponseDTO(token);

    }

}