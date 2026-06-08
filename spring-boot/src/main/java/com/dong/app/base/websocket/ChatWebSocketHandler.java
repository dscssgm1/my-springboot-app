package com.dong.app.base.websocket;

import com.dong.app.base.datatemplate.UserDTO;
import com.dong.app.base.service.WebSocketSessionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.Map;

@Component
public class ChatWebSocketHandler extends TextWebSocketHandler {
    private static final Logger log = LoggerFactory.getLogger(ChatWebSocketHandler.class);

    @Autowired
    private WebSocketSessionService sessionService;

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        UserDTO user = getUserFromSession(session);
        if (user == null) {
            log.warn("WebSocket connection rejected: no user in session");
            try {
                session.close(CloseStatus.POLICY_VIOLATION);
            } catch (Exception e) {
                // ignore
            }
            return;
        }
        sessionService.addSession(user.getId(), session);
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        UserDTO user = getUserFromSession(session);
        if (user != null) {
            sessionService.removeSession(user.getId(), session);
        }
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) {
        // Client-to-server messaging is handled via REST API (POST /api/chat/send).
        // This method is reserved for future use (e.g., typing indicators).
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) {
        log.error("WebSocket transport error for session {}: {}", session.getId(), exception.getMessage());
        UserDTO user = getUserFromSession(session);
        if (user != null) {
            sessionService.removeSession(user.getId(), session);
        }
    }

    /**
     * Extract UserDTO from WebSocket session attributes (copied from HTTP session by handshake interceptor)
     */
    private UserDTO getUserFromSession(WebSocketSession session) {
        Map<String, Object> attrs = session.getAttributes();
        if (attrs == null) return null;
        Object userObj = attrs.get("user");
        if (userObj instanceof UserDTO) {
            return (UserDTO) userObj;
        }
        return null;
    }
}
