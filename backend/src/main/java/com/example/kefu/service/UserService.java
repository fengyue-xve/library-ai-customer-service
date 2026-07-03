package com.example.kefu.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.kefu.dto.LoginDTO;
import com.example.kefu.dto.RegisterDTO;
import com.example.kefu.entity.User;
import com.example.kefu.vo.ResultVO;

import java.util.Map;

public interface UserService extends IService<User> {
    ResultVO<Void> register(RegisterDTO dto);
    ResultVO<Map<String, Object>> login(LoginDTO dto);
}
