package com.dong.app.base.service;

import com.dong.app.base.datatemplates.User;
import com.dong.app.base.businessexception.BusinessException;
import com.dong.app.base.businessexception.ErrorCode;
import com.dong.app.base.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    //查
    public User login(String email, String password) throws BusinessException {
        if(userRepository.is_user_exist(email)) {
            try{
                return userRepository.Get_User_by_email(email, password);
            } catch (EmptyResultDataAccessException e){
                throw new BusinessException(ErrorCode.PASSWORD_ERROR);
            } catch (RuntimeException e){
                throw new BusinessException(e.getMessage());
            }
        } else {
            throw new BusinessException(ErrorCode.USER_NOT_FOUND);
        }
    }

    //增
    public User signup(String email, String password, String name) throws BusinessException{
        //调用数据库
        if(!userRepository.is_user_exist(email)){
            try{return userRepository.Create_a_User(email,password,name);}
            catch (RuntimeException e){throw new BusinessException(e.getMessage());}
        } else {
            throw new BusinessException(ErrorCode.EMAIL_EXISTS);
        }
    }

    //删
    public void cancel(User user, String password) throws BusinessException{
        if(userRepository.is_user_exist(user.getEmail())){
            try{userRepository.Delete_a_User(user, password);}
            catch (RuntimeException e){throw new BusinessException(e.getMessage());}
        } else {
            throw new BusinessException(ErrorCode.USER_NOT_FOUND);
        }
    }

    //改
    public void update(User user, String email, String name) throws BusinessException {
        if(userRepository.is_user_exist(user.getEmail())){
            try{userRepository.Update_User(user, email, name);}
            catch (RuntimeException e){throw new BusinessException(e.getMessage());}
        } else {
            throw new BusinessException(ErrorCode.USER_NOT_FOUND);
        }
        user.setEmail(email);
        user.setName(name);
    }

    public void change_password(String email, String new_password, String old_password) throws BusinessException{
        User user = login(email, old_password);
        try{userRepository.Change_Password(user, new_password);}
        catch (RuntimeException e){
            throw new BusinessException(e.getMessage());
        }
    }
}
