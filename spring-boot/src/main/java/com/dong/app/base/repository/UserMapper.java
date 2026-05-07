package com.dong.app.base.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dong.app.base.datatemplates.User;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

@Mapper
public interface UserMapper extends BaseMapper<User> {
    @Select("SELECT * FROM users WHERE email = #{email}")
    User getUserByEmail(String email);
    }
