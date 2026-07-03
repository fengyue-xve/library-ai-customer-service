package com.example.kefu.controller;

import com.example.kefu.dto.LoginDTO;
import com.example.kefu.dto.RegisterDTO;
import com.example.kefu.service.UserService;
import com.example.kefu.vo.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResultVO<?> register(@RequestBody RegisterDTO dto) {
        return userService.register(dto);
    }

    @PostMapping("/login")
    public ResultVO<?> login(@RequestBody LoginDTO dto) {
        return userService.login(dto);
    }
}
