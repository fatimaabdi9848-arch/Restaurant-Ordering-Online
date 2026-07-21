package com.restaurant.User;

import com.restaurant.User.DTO.UserRequestDTO;
import com.restaurant.User.DTO.UserResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers(){

        return ResponseEntity.ok(
                userService.getAllUsers()
        );

    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(
            @PathVariable Long id){

        return ResponseEntity.ok(
                userService.getUserById(id)
        );

    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(
            @Valid @RequestBody UserRequestDTO request){


        return new ResponseEntity<>(
                userService.createUser(request),
                HttpStatus.CREATED
        );

    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserRequestDTO request){


        return ResponseEntity.ok(
                userService.updateUser(id, request)
        );

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(
            @PathVariable Long id){


        userService.deleteUser(id);


        return ResponseEntity.ok(
                "User deleted successfully"
        );

    }

}