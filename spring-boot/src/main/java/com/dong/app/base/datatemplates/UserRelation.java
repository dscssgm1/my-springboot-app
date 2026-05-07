package com.dong.app.base.datatemplates;

import java.util.List;

public class UserRelation {
    private List<Friend> friends;

    public void setFriends(List<Friend> friends) {
        this.friends = friends;
    }

    public List<Friend> getFriends() {
        return friends;
    }
}
