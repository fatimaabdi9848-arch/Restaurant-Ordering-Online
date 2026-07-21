package com.restaurant.User.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponseDTO {

    private Long userID;

    private String fullName;

    private String email;

    private String phone;

    private String role;

}