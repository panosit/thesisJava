package com.dit.hua.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class UserAccount {
    @Id
    @NotBlank
    private String username;

    @NotBlank
    private String displayName;

    @NotBlank
    private String role;

    @NotBlank
    private String password;

    protected UserAccount() {
    }

    public UserAccount(String username, String displayName, String role, String password) {
        this.username = username;
        this.displayName = displayName;
        this.role = role;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getRole() {
        return role;
    }

    @JsonIgnore
    public String getPassword() {
        return password;
    }
}
