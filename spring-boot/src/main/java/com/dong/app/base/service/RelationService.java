package com.dong.app.base.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dong.app.base.datatemplates.Friend;
import com.dong.app.base.datatemplates.UserRelation;

public interface RelationService extends IService<Friend> {
    public UserRelation getUserFriends(long userID);
}
