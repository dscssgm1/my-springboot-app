package com.dong.app.base.service;

import com.dong.app.base.datatemplate.Friend;
import com.dong.app.base.datatemplate.UserDTO;
import com.dong.app.base.repository.FriendMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FriendService {
    @Autowired
    private FriendMapper friendMapper;

    public List<Friend> get_Friends(UserDTO userDTO){
        return friendMapper.Select_All_friends(userDTO.getId());
    }

    public Boolean add_Friend(UserDTO userDTO, Friend friend){
        return friendMapper.Add_Friend(userDTO.getId(), friend.getId()) != 0;
    }

    public Boolean del_Friend(UserDTO userDTO, Friend friend){
        return friendMapper.Del_Friend(userDTO.getId(), friend.getId()) != 0;
    }

    public int del_User_All_Friends(UserDTO userDTO){
        return friendMapper.Del_User(userDTO.getId());
    }
}
