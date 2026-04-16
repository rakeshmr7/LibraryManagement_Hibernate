package com.example.dao;

import com.example.dto.Member;

public interface MemberDao {
    public void registerMember(Member member);
    public boolean memberLogin(int memberId, String password);
    public void issueBook(int memberId, int bookId);
    public void returnBook(int memberId, int bookId);
    public void searchBook(int memberId, int bookId);
    public void memberLogout();
}
