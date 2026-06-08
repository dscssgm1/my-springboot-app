package com.dong.app.base.controller;

import com.dong.app.base.datatemplate.ApiResponse;
import com.dong.app.base.datatemplate.Friend;
import com.dong.app.base.datatemplate.UserDTO;
import com.dong.app.base.repository.FriendMapper;
import com.dong.app.base.service.FriendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api")
@RestController
public class FriendApiController {
    @Autowired
    private FriendService friendService;

    @PostMapping("/addfriend")
    public ApiResponse<Void> AddFriend(@SessionAttribute(value = "user", required = true)UserDTO user, @RequestBody Friend friend){
        if(friendService.add_Friend(user, friend)){
            return ApiResponse.success("添加成功", null);
        }else{
            return ApiResponse.error("已是好友关系");
        }
    }

    @PostMapping("/friends")
    public ApiResponse<List<Friend>> Friends(@SessionAttribute(value = "user", required = true)UserDTO userDTO){
        return ApiResponse.success(friendService.get_Friends(userDTO));
    }

    @PostMapping("/delfriend")
    public ApiResponse<Void> DelFriend(@SessionAttribute(value = "user", required = true)UserDTO userDTO, @RequestBody Friend friend){
        if(friendService.del_Friend(userDTO, friend)){
            return ApiResponse.success("删除成功", null);
        }else{
            return ApiResponse.error("对方不是您的好友");
        }
    }
}
