package com.picpaytest.dtos;

import com.picpaytest.domain.user.UserType;

import java.math.BigDecimal;

public record UserDTO(String fullName, String document, String email, String password, BigDecimal balance, UserType type) {
}