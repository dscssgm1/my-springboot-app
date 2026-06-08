package com.dong.app.base.datatemplate;

public class Friend extends UserDTO {
    public static Friend Usertrans4Friend(User user){
        return Friend.UserDTOtans4Friend(Friend.Usertrans4DTO(user));

    }

    public static Friend UserDTOtans4Friend(UserDTO user){
        Friend friend = new Friend();
        friend.setId(user.getId());
        friend.setEmail(user.getEmail());
        friend.setName(user.getName());
        return friend;
    }
}
