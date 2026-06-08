package com.dong.app.base.filter;

import com.dong.app.base.datatemplate.ApiResponse;
import com.dong.app.base.datatemplate.UserDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 登录拦截器 —— 校验 Session 中是否有登录用户
 *
 * 配合 App.java 中的 WebMvcConfigurer 使用，
 * 拦截需要登录的接口（如 /api/user/**）。
 */
@Component
public class LoginInterceptor implements HandlerInterceptor {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response,
                             Object handler) throws Exception {
        HttpSession session = request.getSession(false);  // false = 不自动创建新 session

        if (session == null || session.getAttribute("user") == null) {
            response.setStatus(401);
            response.setContentType("application/json;charset=UTF-8");
            ApiResponse<Void> errorResp = ApiResponse.error(401, "请先登录");
            response.getWriter().write(objectMapper.writeValueAsString(errorResp));
            return false;
        }

        return true;  // 放行
    }
}
