package com.dong.app.base.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dong.app.base.datatemplates.Friend;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface RelationMapper extends BaseMapper<Friend> {
    @Select("SELECT * FROM relation WHERE users_id = #{userID}")
    List<Friend> getUserFriends(long userID);
}
