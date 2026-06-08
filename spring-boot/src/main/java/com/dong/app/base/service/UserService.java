package com.dong.app.base.service;

import com.dong.app.base.businessexception.BusinessException;
import com.dong.app.base.businessexception.ErrorCode;
import com.dong.app.base.datatemplate.User;
import com.dong.app.base.datatemplate.UserDTO;
import com.dong.app.base.repository.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.DuplicateFormatFlagsException;

@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;

    public User Login(String email, String password){
        User user = getUserbyEmail(email);
        if(password.equals(user.getPassword())){
            return user;
        }else{
            throw new BusinessException(ErrorCode.PASSWORD_ERROR);
        }
    }

    public User Signup(User user){
        try {
            System.out.println(user.getId());
            userMapper.insert(user);
            System.out.println(user.getId());
            return user;
        } catch (DuplicateKeyException e){
            throw new BusinessException(ErrorCode.EMAIL_EXISTS);
        }
    }

    public Boolean Deregister(UserDTO user, String password){
        User user1 = userMapper.selectById(user.getId());
        if(user1 == null || !user1.getPassword().equals(password)) {
            return false;
        }
        userMapper.deleteById(user1);
        return true;
    }

    public User getUserbyEmail(String email){
        User user = userMapper.selectByEmail(email);
        if(user != null){
            return user;
        } else {
            throw new BusinessException(ErrorCode.USER_NOT_FOUND);
        }
    }
}
