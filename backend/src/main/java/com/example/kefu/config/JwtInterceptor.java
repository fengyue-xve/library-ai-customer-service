package com.example.kefu.config;

import com.example.kefu.exception.BusinessException;
import com.example.kefu.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new BusinessException(401, "未登录或token已过期");
        }

        String token = authHeader.substring(7);
        if (!JwtUtil.validateToken(token)) {
            throw new BusinessException(401, "未登录或token已过期");
        }

        Long userId = JwtUtil.getUserId(token);
        Integer roleId = JwtUtil.getRoleId(token);
        request.setAttribute("userId", userId);
        request.setAttribute("roleId", roleId);
        return true;
    }
}
