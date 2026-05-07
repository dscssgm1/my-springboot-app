package com.dong.app.base.datatemplates;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class UserDTO {
    private long Id;
    private String Email;
    private String Name;

    public void setId(long Id){this.Id = Id;}
    public long getId(){return this.Id;}
    public void setEmail(String Email){this.Email = Email;}
    public String getEmail(){return this.Email;}
    public void setName(String Name){this.Name = Name;}
    public String getName(){return this.Name;}

    public UserDTO(User user){
        this.Id = user.getId();
        this.Email = user.getEmail();
        this.Name = user.getName();
    }

    public static UserDTO tranlatetoDTO(User user){
        return new UserDTO(user);
    }
}
