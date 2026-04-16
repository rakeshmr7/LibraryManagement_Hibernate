package com.example.dto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int memeberId;
    private String memberName;
    private String phoneNumber;
    private String password;
    public Member(String memberName, String phoneNumber, String password) {
        this.memberName = memberName;
        this.phoneNumber = phoneNumber;
        this.password = password;
    }
    public Member(int memeberId, String memberName, String phoneNumber, String password) {
        this.memeberId = memeberId;
        this.memberName = memberName;
        this.phoneNumber = phoneNumber;
        this.password = password;
    }
    public Member() {
    }
    public int getMemeberId() {
        return memeberId;
    }
    public void setMemeberId(int memeberId) {
        this.memeberId = memeberId;
    }
    public String getMemberName() {
        return memberName;
    }
    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    @Override
    public String toString() {
        return "Member [memeberId=" + memeberId + ", memberName=" + memberName + ", phoneNumber=" + phoneNumber + "]";
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

}
