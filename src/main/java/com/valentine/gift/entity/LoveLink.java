package com.valentine.gift.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "love_link")
public class LoveLink {

    @Id
    private String token;

    private String name;

    private boolean used = false;

    // ✅ MANUAL GETTERS & SETTERS (IMPORTANT)
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getName() {
        return name;   // ✅ THIS WILL FIX THE ERROR
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isUsed() {
        return used;
    }

    public void setUsed(boolean used) {
        this.used = used;
    }
}
