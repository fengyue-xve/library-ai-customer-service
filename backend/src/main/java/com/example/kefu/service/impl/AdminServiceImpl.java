package com.example.kefu.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.kefu.dto.LoginDTO;
import com.example.kefu.entity.Admin;
import com.example.kefu.mapper.AdminMapper;
import com.example.kefu.service.AdminService;
import com.example.kefu.utils.BCryptUtil;
import com.example.kefu.utils.JwtUtil;
import com.example.kefu.vo.ResultVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminMapper adminMapper;

    @Override
    public ResultVO<Map<String, Object>> login(LoginDTO dto) {
        // 查用户
        LambdaQueryWrapper<Admin> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Admin::getUsername, dto.getUsername());
        Admin admin = adminMapper.selectOne(wrapper);

        if (admin == null) {
            return ResultVO.fail("用户名或密码错误");
        }
        if (admin.getStatus() == 0) {
            return ResultVO.fail("账号已被禁用");
        }
        if (!BCryptUtil.matches(dto.getPassword(), admin.getPassword())) {
            return ResultVO.fail("用户名或密码错误");
        }

        // 生成 token（注意 JwtUtil 的参数已改为 username）
        String token = JwtUtil.generateToken(admin.getId(), admin.getUsername(), admin.getRole());

        Map<String, Object> result = new HashMap<>();
        result.put("token", token);
        result.put("userId", admin.getId());
        result.put("username", admin.getUsername());
        result.put("name", admin.getName());
        result.put("role", admin.getRole());
        return ResultVO.success("登录成功", result);
    }
}