package com.dong.app.base.repository;

import com.dong.app.base.datatemplate.ChatMessage;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatMapper {

    @Insert("INSERT INTO messages(sender_id, receiver_id, content) VALUES (#{senderId}, #{receiverId}, #{content})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(ChatMessage message);

    @Select("SELECT id, sender_id AS senderId, receiver_id AS receiverId, content, " +
            "created_at AS createdAt, is_read AS isRead " +
            "FROM messages WHERE id = #{id}")
    ChatMessage selectById(@Param("id") Long id);

    @Select("SELECT * FROM (" +
            "SELECT id, sender_id AS senderId, receiver_id AS receiverId, content, " +
            "created_at AS createdAt, is_read AS isRead " +
            "FROM messages " +
            "WHERE ((sender_id = #{userId} AND receiver_id = #{friendId}) " +
            "   OR (sender_id = #{friendId} AND receiver_id = #{userId})) " +
            "ORDER BY id DESC " +
            "LIMIT 30" +
            ") t ORDER BY id ASC")
    List<ChatMessage> selectHistory(@Param("userId") Long userId, @Param("friendId") Long friendId);

    @Select("SELECT * FROM (" +
            "  SELECT id, sender_id AS senderId, receiver_id AS receiverId, content, " +
            "  created_at AS createdAt, is_read AS isRead " +
            "  FROM messages " +
            "  WHERE ((sender_id = #{userId} AND receiver_id = #{friendId}) " +
            "     OR (sender_id = #{friendId} AND receiver_id = #{userId})) " +
            "     AND id < #{beforeId} " +
            "  ORDER BY id DESC " +
            "  LIMIT 30" +
            ") t ORDER BY id ASC")
    List<ChatMessage> selectHistoryBefore(@Param("userId") Long userId,
                                           @Param("friendId") Long friendId,
                                           @Param("beforeId") Long beforeId);

    @Select("SELECT id, sender_id AS senderId, receiver_id AS receiverId, content, " +
            "created_at AS createdAt, is_read AS isRead " +
            "FROM messages " +
            "WHERE ((sender_id = #{userId} AND receiver_id = #{friendId}) " +
            "   OR (sender_id = #{friendId} AND receiver_id = #{userId})) " +
            "AND id > #{afterId} " +
            "ORDER BY id ASC")
    List<ChatMessage> selectNewMessages(@Param("userId") Long userId,
                                         @Param("friendId") Long friendId,
                                         @Param("afterId") Long afterId);

    @Select("SELECT id, sender_id AS senderId, receiver_id AS receiverId, content, " +
            "created_at AS createdAt, is_read AS isRead " +
            "FROM messages " +
            "WHERE receiver_id = #{userId} AND id > #{afterId} " +
            "ORDER BY id ASC")
    List<ChatMessage> selectNewReceivedMessages(@Param("userId") Long userId,
                                                 @Param("afterId") Long afterId);
}
