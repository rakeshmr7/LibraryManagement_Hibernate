package com.example.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int adminId;
    private String adminName;
    private String phoneNumber;
    private String password;
    public Admin(String adminName, String phoneNumber, String password) {
        this.adminName = adminName;
        this.phoneNumber = phoneNumber;
        this.password = password;
    }
    public Admin(int adminId, String adminName, String phoneNumber, String password) {
        this.adminId = adminId;
        this.adminName = adminName;
        this.phoneNumber = phoneNumber;
        this.password = password;
    }
    
    public Admin() {
    }
    public int getAdminId() {
        return adminId;
    }
    public void setAdminId(int adminId) {
        this.adminId = adminId;
    }
    public String getAdminName() {
        return adminName;
    }
    public void setAdminName(String adminName) {
        this.adminName = adminName;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    @Override
    public String toString() {
        return "Admin [adminId=" + adminId + ", adminName=" + adminName + ", phoneNumber=" + phoneNumber + "]";
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    

}
