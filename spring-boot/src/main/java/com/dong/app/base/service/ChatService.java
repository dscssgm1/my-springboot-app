package com.dong.app.base.service;

import com.dong.app.base.datatemplate.ChatMessage;
import com.dong.app.base.datatemplate.UserDTO;
import com.dong.app.base.repository.ChatMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {
    @Autowired
    private ChatMapper chatMapper;

    @Autowired
    private WebSocketSessionService webSocketSessionService;

    /**
     * Send a message from the current user to a friend.
     * Saves to database and pushes to recipient via WebSocket if connected.
     */
    public ChatMessage sendMessage(UserDTO sender, Long receiverId, String content) {
        ChatMessage message = new ChatMessage();
        message.setSenderId(sender.getId());
        message.setReceiverId(receiverId);
        message.setContent(content);
        chatMapper.insert(message);

        // Re-fetch to get server-generated fields (id, createdAt)
        message = chatMapper.selectById(message.getId());

        // Push to recipient via WebSocket (if they are connected)
        webSocketSessionService.pushToUser(receiverId, message);

        return message;
    }

    /**
     * Get all chat history between current user and a friend
     */
    public List<ChatMessage> getHistory(UserDTO user, Long friendId) {
        return chatMapper.selectHistory(user.getId(), friendId);
    }

    /**
     * Get new messages after a given message ID between current user and a friend
     */
    public List<ChatMessage> getNewMessages(UserDTO user, Long friendId, Long afterId) {
        return chatMapper.selectNewMessages(user.getId(), friendId, afterId);
    }

    /**
     * Get all new received messages for the current user (across all friends)
     * Used for polling when no specific friend is selected yet
     */
    public List<ChatMessage> getNewReceivedMessages(UserDTO user, Long afterId) {
        return chatMapper.selectNewReceivedMessages(user.getId(), afterId);
    }
}
