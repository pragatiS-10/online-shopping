package com.example.onlineshopping.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "web_user")
public class WebUserEntity {

    @Id
    private String loginId;
    private String password;
    private String stateOfUser;

    public WebUserEntity() {
    }

    public WebUserEntity(String loginId, String password, String stateOfUser) {
        this.loginId = loginId;
        this.password = password;
        this.stateOfUser = stateOfUser;
    }

    public String getLoginId() {
        return loginId;
    }

    public void setLoginId(String loginId) {
        this.loginId = loginId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getStateOfUser() {
        return stateOfUser;
    }

    public void setStateOfUser(String stateOfUser) {
        this.stateOfUser = stateOfUser;
    }
}