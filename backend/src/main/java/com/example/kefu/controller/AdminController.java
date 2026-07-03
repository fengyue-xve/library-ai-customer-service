package com.example.kefu.controller;

import com.example.kefu.dto.LoginDTO;
import com.example.kefu.service.AdminService;
import com.example.kefu.vo.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;

    @PostMapping("/login")
    public ResultVO<?> login(@RequestBody LoginDTO dto) {
        return adminService.login(dto);
    }
}