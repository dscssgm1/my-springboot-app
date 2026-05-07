package com.dong.app.base.repository;

import com.dong.app.base.datatemplates.User;
import com.dong.app.base.businessexception.BusinessException;
import com.dong.app.base.businessexception.ErrorCode;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;


@Repository
@Transactional
public class UserRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public boolean is_user_exist(String email) throws RuntimeException{
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM users WHERE email = ?", (ResultSet rs, int row) -> rs.getLong(1), email) != 0;
    }

    public User Create_a_User(String email, String password, String name) throws BusinessException{
        KeyHolder holder = new GeneratedKeyHolder();
        try {
            if(1 != jdbcTemplate.update((Connection conn) -> {
                PreparedStatement ps = conn.prepareStatement("INSERT INTO users(email,password,name) VALUES(?,?,?)", Statement.RETURN_GENERATED_KEYS);
                ps.setObject(1,email);
                ps.setObject(2,password);
                ps.setObject(3,name);
                return ps;
            }, holder)) {
                throw new BusinessException("新建用户失败！");
            }
        } catch (DataIntegrityViolationException e){
            if (e.getMessage().contains("Duplicate entry") &&
                    e.getMessage().contains("users.email")) {
                throw new BusinessException(ErrorCode.EMAIL_EXISTS);
            }
        }
        User user = new User();
        user.setId(holder.getKey().longValue());
        user.setName(name);
        user.setEmail(email);
        return user;
    }

    public void Delete_a_User(User user, String password) throws RuntimeException{
        if (1 != jdbcTemplate.update("DELETE FROM users WHERE email = ? AND password = ?",user.getEmail(), password)){
            throw new RuntimeException("删除失败");
        }
    }

    public User Get_User_by_email(String email, String password) throws RuntimeException{
        return jdbcTemplate.queryForObject("SELECT id,email,name FROM users WHERE email = ? AND password = ?", (ResultSet rs, int rowNum) -> {
            User user = new User();
            user.setId(rs.getLong("id"));
            user.setEmail(rs.getString("email"));
            user.setName(rs.getString("name"));
            return user;
        }, email, password);
    }

    public void Update_User(User user, String email, String name) throws RuntimeException {
        if(1 != jdbcTemplate.update("UPDATE users SET email = ? , name = ? WHERE email = ?", email, name, user.getEmail())){
            throw new RuntimeException("更改失败");
        }
    }

    public void Change_Password(User user, String new_password) throws RuntimeException {
        if(1 != jdbcTemplate.update("UPDATE users SET password = ? WHERE email = ?", new_password, user.getEmail())){
            throw new RuntimeException("更改密码失败");
        }
    }
}