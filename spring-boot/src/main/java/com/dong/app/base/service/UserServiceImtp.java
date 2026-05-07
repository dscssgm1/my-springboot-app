package com.dong.app.base.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dong.app.base.businessexception.BusinessException;
import com.dong.app.base.businessexception.ErrorCode;
import com.dong.app.base.repository.UserMapper;
import com.dong.app.base.datatemplates.User;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class UserServiceImtp extends ServiceImpl<UserMapper, User> implements UserService{
    @Override
    public User login(String email, String password) {
        User user;
        try {
            user = this.baseMapper.getUserByEmail(email);
            if(user == null){throw new BusinessException(ErrorCode.USER_NOT_FOUND);}
            if(Objects.equals(user.getPassword(), password)){
                return user;
            }else{
                throw new BusinessException(ErrorCode.PASSWORD_ERROR);
            }
        } catch (RuntimeException e){
            throw new BusinessException(e.getMessage());
        }
    }

    @Override
    public User signup(String email, String password, String name) {
        User user = new User();
        user.setEmail(email);
        user.setPassword(password);
        user.setName(name);
        try {
            this.baseMapper.insert(user);
            return user;
        }catch (RuntimeException e){
            throw new BusinessException(ErrorCode.SYSTEM_ERROR);
        }
    }
}
