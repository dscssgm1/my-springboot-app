package com.dong.app.base.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dong.app.base.datatemplates.Friend;
import com.dong.app.base.datatemplates.UserRelation;
import com.dong.app.base.repository.RelationMapper;
import com.dong.app.base.repository.UserMapper;

public class RelationServiceImtp extends ServiceImpl<RelationMapper, Friend> implements RelationService {

    @Override
    public UserRelation getUserFriends(long userID) {
        UserRelation userRelation = new UserRelation();
        userRelation.setFriends(this.baseMapper.getUserFriends(userID));
        return userRelation;
    }
}
