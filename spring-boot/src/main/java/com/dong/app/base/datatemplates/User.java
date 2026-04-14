package com.dong.app.base.datatemplates;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class User {
    private long Id;
    private String Email;
    private String Name;
    private  String Password;

    public void setId(long Id){this.Id = Id;}
    public long getId(){return this.Id;}
    public void setEmail(String Email){this.Email = Email;}
    public String getEmail(){return this.Email;}
    public void setName(String Name){this.Name = Name;}
    public String getName(){return this.Name;}
    public  void setPassword(String Password){this.Password = Password;}
    public String getPassword(){return Password;}
}
