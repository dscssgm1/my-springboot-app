package com.dong.app.base.datatemplates;

import java.sql.Time;

public class ChatRuqust {
    private long senderID;
    private long recvID;
    private String message;
    private Time sendTime;

    public long getSenderID() {
        return senderID;
    }

    public void setSenderID(long senderID) {
        this.senderID = senderID;
    }

    public void setRecvID(long recvID) {
        this.recvID = recvID;
    }

    public long getRecvID() {
        return recvID;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setSendTime(Time sendTime) {
        this.sendTime = sendTime;
    }

    public Time getSendTime() {
        return sendTime;
    }
}
