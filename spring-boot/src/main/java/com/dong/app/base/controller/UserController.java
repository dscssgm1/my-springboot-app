package com.dong.app.base.controller;

import com.dong.app.base.businessexception.BusinessException;
import com.dong.app.base.datatemplates.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.dong.app.base.service.UserService;

//api

@RestController
@RequestMapping("/api")
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping("/login")
    public ApiResponse<UserDTO> login(@RequestBody ApiRequst requst) {
        ApiResponse<UserDTO> response;
        try{
            UserDTO userDTO = UserDTO.tranlatetoDTO(userService.login(requst.getEmail(),requst.getPassword()));
            response= ApiResponse.success(userDTO, "登录成功");
        }catch (BusinessException e){
            response = ApiResponse.error("登录失败");
        }
        return response;
    }

    @PostMapping("/signup")
    public ApiResponse<UserDTO> signup(@RequestBody ApiRequst requst){
        ApiResponse<UserDTO> response;
        try{
            UserDTO userDTO = UserDTO.tranlatetoDTO(userService.signup(requst.getEmail(), requst.getPassword(), requst.getName()));
            response = ApiResponse.success(userDTO, "注册成功");
        }catch (BusinessException e){
            response = ApiResponse.error("注册失败");
        }
        return response;
    }
}
