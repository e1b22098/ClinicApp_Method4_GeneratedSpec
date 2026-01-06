package com.unknownclinic.appointment.entity;

/**
 * 管理者エンティティ
 */
public class Admin {
    private Long adminId;
    private String adminIdString;
    private String password;

    // Getters and Setters
    public Long getAdminId() {
        return adminId;
    }

    public void setAdminId(Long adminId) {
        this.adminId = adminId;
    }

    public String getAdminIdString() {
        return adminIdString;
    }

    public void setAdminIdString(String adminIdString) {
        this.adminIdString = adminIdString;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

