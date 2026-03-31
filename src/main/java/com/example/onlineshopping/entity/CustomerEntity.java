package com.example.onlineshopping.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "customer")
public class CustomerEntity {

    @Id
    private String id;
    private String address;
    private String phone;
    private String email;

    @OneToOne
    @JoinColumn(name = "customer_id", referencedColumnName = "loginId")
    private WebUserEntity webUser;

    public CustomerEntity() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public WebUserEntity getWebUser() {
        return webUser;
    }

    public void setWebUser(WebUserEntity webUser) {
        this.webUser = webUser;
    }
}