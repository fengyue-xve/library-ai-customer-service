package com.example.kefu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.kefu.dto.LoginDTO;
import com.example.kefu.dto.RegisterDTO;
import com.example.kefu.entity.User;
import com.example.kefu.mapper.UserMapper;
import com.example.kefu.service.UserService;
import com.example.kefu.utils.BCryptUtil;
import com.example.kefu.utils.JwtUtil;
import com.example.kefu.vo.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public ResultVO<Void> register(RegisterDTO dto) {
        if (dto.getUsername() == null || dto.getUsername().isBlank()) {
            return ResultVO.fail("用户名不能为空");
        }
        if (dto.getPassword() == null || dto.getPassword().length() < 6) {
            return ResultVO.fail("密码长度不能少于6位");
        }

        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, dto.getUsername());
        if (userMapper.selectCount(wrapper) > 0) {
            return ResultVO.fail("用户名已存在");
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(BCryptUtil.encode(dto.getPassword()));
        user.setNickname(dto.getNickname() != null ? dto.getNickname() : dto.getUsername());
        user.setStatus(1);
        save(user);
        return ResultVO.success("注册成功", null);
    }

    @Override
    public ResultVO<Map<String, Object>> login(LoginDTO dto) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, dto.getUsername());
        User user = userMapper.selectOne(wrapper);

        if (user == null) {
            return ResultVO.fail("用户名或密码错误");
        }
        if (user.getStatus() == 0) {
            return ResultVO.fail("账号已被禁用");
        }
        if (!BCryptUtil.matches(dto.getPassword(), user.getPassword())) {
            return ResultVO.fail("用户名或密码错误");
        }

        String token = JwtUtil.generateToken(user.getId(), user.getUsername(), 2);

        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("userId", user.getId());
        result.put("username", user.getUsername());
        result.put("nickname", user.getNickname());
        result.put("role", 2);
        return ResultVO.success("登录成功", result);
    }
}
