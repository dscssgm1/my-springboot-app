package com.dong.app.base.datatemplates;

public class ApiRequst {
    private String email;
    private String name;
    private String password;


    public ApiRequst(String emile, String name, String password){
        this.email = emile;
        this.password = password;
        this.name = name;
    }

    public void setEmail(String emile) {
        this.email = emile;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
