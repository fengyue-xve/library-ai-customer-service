package com.example.kefu.service;
import com.example.kefu.dto.LoginDTO;
import com.example.kefu.vo.ResultVO;
import java.util.Map;

public interface AdminService {
    ResultVO<Map<String, Object>> login(LoginDTO dto);
}