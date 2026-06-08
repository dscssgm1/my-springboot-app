package com.dong.app.base.controller;

import com.dong.app.base.datatemplate.*;
import com.dong.app.base.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/chat")
@RestController
public class ChatApiController {
    @Autowired
    private ChatService chatService;

    /**
     * Send a message to a friend
     */
    @PostMapping("/send")
    public ApiResponse<ChatMessage> Send(@SessionAttribute(value = "user", required = true) UserDTO user,
                                          @RequestBody SendMessageRequest request) {
        if (request.getReceiverId() == null || request.getContent() == null || request.getContent().trim().isEmpty()) {
            return ApiResponse.error("消息内容不能为空");
        }
        ChatMessage message = chatService.sendMessage(user, request.getReceiverId(), request.getContent().trim());
        return ApiResponse.success("发送成功", message);
    }

    /**
     * Get chat history with a friend
     */
    @PostMapping("/history")
    public ApiResponse<List<ChatMessage>> History(@SessionAttribute(value = "user", required = true) UserDTO user,
                                                    @RequestBody Friend friend) {
        if (friend.getId() == null) {
            return ApiResponse.error("请指定好友");
        }
        List<ChatMessage> messages = chatService.getHistory(user, friend.getId());
        return ApiResponse.success(messages);
    }

}
