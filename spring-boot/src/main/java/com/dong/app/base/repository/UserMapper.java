package com.dong.app.base.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dong.app.base.datatemplate.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

@Repository
public interface UserMapper extends BaseMapper<User> {
    @Select("SELECT id,email,password,name FROM users WHERE email = #{email}")
    User selectByEmail(@Param("email") String email);
}
