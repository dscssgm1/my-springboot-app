package com.dong.app.base.datatemplate;

public class SignupRequest extends LoginRequest {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
