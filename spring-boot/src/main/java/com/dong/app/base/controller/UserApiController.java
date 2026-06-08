package com.dong.app.base.controller;

import com.dong.app.base.businessexception.BusinessException;
import com.dong.app.base.datatemplate.*;
import com.dong.app.base.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api")
@RestController
public class UserApiController {
    @Autowired
    private UserService userService;

    @PostMapping("/findfriend")
    public ApiResponse<Friend> FindFriend(@RequestBody LoginRequest request){
        try {
            return ApiResponse.success(Friend.Usertrans4Friend(userService.getUserbyEmail(request.getEmail())));
        } catch (BusinessException b){
            return ApiResponse.error(b.getMessage());
        }
    }

    @PostMapping("/login")
    public ApiResponse<UserDTO> login(@RequestBody LoginRequest loginRequest, HttpSession session){
        //验证邮箱密码是否正确
        try {
            User user = userService.Login(loginRequest.getEmail(), loginRequest.getPassword());
            UserDTO userDTO = UserDTO.Usertrans4DTO(user);
            //添加session
            session.setAttribute("user", userDTO);
            return ApiResponse.success(userDTO);
        }catch (BusinessException b){
            return ApiResponse.error(b.getMessage());
        }
    }

    @PostMapping("/signup")
    public ApiResponse<UserDTO> signup(@RequestBody User user, HttpSession session){
        //创建新的用户
        try {
            User complate_user = userService.Signup(user);
            UserDTO userDTO = UserDTO.Usertrans4DTO(complate_user);
            //添加session
            session.setAttribute("user", userDTO);
            return ApiResponse.success(userDTO);
        }catch (BusinessException b){
            return ApiResponse.error(b.getMessage());
        }
    }

    @PostMapping("/logout")
    public ApiResponse<Void> logout(HttpSession session){
        if(session.getAttribute("user") != null){
            session.invalidate();
            return ApiResponse.success("登出成功", null);
        }else{
            return ApiResponse.error("未登录");
        }
    }

    @PostMapping("/deregister")
    public ApiResponse<Void> deregister(@RequestBody String password, HttpSession session){
        UserDTO user = (UserDTO)session.getAttribute("user");
        if(userService.Deregister(user, password)){
            session.invalidate();
            return ApiResponse.success("注销成功", null);
        } else {
            return ApiResponse.error("注销失败，没有此用户");
        }
    }
}
