package com.dong.app.base.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dong.app.base.datatemplates.User;
import org.springframework.stereotype.Service;


public interface UserService extends IService<User> {
    public User login(String email, String password);

    public User signup(String email, String password,  String name);
}
