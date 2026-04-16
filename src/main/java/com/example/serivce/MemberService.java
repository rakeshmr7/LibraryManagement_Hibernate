package com.example.serivce;


import com.example.dao.MemberDao;
import com.example.dao.MemberDaoImpl;
import com.example.dto.Member;

public class MemberService {
    MemberDao dao;
    public MemberService(){
        dao = new MemberDaoImpl();
    }
    public void registerMember(Member member){
        dao.registerMember(member);
    }
    public boolean memberLogin(int memberId, String password){
        return dao.memberLogin(memberId, password);
    }
    public void issueBook(int memberId, int bookId){
        dao.issueBook(memberId, bookId);
    }
    public void returnBook(int memberId, int bookId){
        dao.returnBook(memberId, bookId);
    }
    public void searchBook(int memberId, int bookId){
        dao.searchBook(memberId, bookId);
    }
    public void memberLogout(){
        dao.memberLogout();
    }
}
