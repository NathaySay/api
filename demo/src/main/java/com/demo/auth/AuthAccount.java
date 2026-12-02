package com.demo.auth;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import com.demo.user.UserProfile;

@Document(collection = "auth_accounts")
public class AuthAccount {
    @Id
    private Long id;

    @DBRef
    private UserProfile user;

    private String passwordHash;

    private String role;

    protected AuthAccount() {
    }

    public AuthAccount(UserProfile user, String passwordHash, String role) {
        this.user = user;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public UserProfile getUser() {
        return user;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public String getRole() {
        return role;
    }
}
