package com.dong.app.base.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dong.app.base.datatemplate.Friend;
import com.dong.app.base.datatemplate.UserDTO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FriendMapper {
    @Select("SELECT u.id, u.email, u.name FROM friends f JOIN users u ON f.friend_id = u.id WHERE f.user_id = #{userId}")
    List<Friend> Select_All_friends(Long userId);

    @Insert("INSERT INTO friends(user_id, friend_id) VALUES (#{userId}, #{friendId}),(#{friendId}, #{userId})")
    int Add_Friend(Long userId, Long friendId);

    @Delete("DELETE FROM friends WHERE (user_id = #{userId} AND friend_id = #{friendId}) OR (user_id = #{friendId} AND friend_id = #{userId})")
    int Del_Friend(Long userId, Long friendId);

    @Delete("DELETE FROM friends WHERE user_id = #{userId} OR friend_id = #{userId}")
    int Del_User(Long userId);
}
