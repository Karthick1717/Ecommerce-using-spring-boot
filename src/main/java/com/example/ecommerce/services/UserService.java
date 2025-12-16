package com.example.ecommerce.services;

import com.example.ecommerce.dto.UserRequestDto;
import com.example.ecommerce.dto.UserResponseDto;

public interface UserService {
	
    UserResponseDto getUserById(Long id);

	UserResponseDto registerUser(UserRequestDto dto);
}
