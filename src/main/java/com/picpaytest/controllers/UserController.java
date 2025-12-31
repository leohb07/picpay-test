package com.picpaytest.controllers;

import com.picpaytest.domain.user.User;
import com.picpaytest.dtos.UserAddBalanceDTO;
import com.picpaytest.dtos.UserDTO;
import com.picpaytest.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController()
@RequestMapping("/users")
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping
    public ResponseEntity<User> create(@RequestBody  UserDTO dto) {
        User newUser = this.userService.create(dto);
        return new ResponseEntity<>(newUser, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAll() {
        List<User> users = this.userService.findAll();
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @PatchMapping("{id}")
    public ResponseEntity<String> addBalance(@PathVariable Long id, @RequestBody UserAddBalanceDTO dto) throws Exception {
        this.userService.addBalance(id, dto);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
