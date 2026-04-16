package com.example.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.dto.Book;
import com.example.dto.Member;

public class MemberDaoImpl implements MemberDao {
    SessionFactory factory;
    Session session;
    Transaction tx;

    public MemberDaoImpl() {
        
    }
    @Override
    public void registerMember(Member member){
        try{
            factory = new Configuration()
                    .configure("hiber.cfg.xml")
                    .addAnnotatedClass(Member.class)
                    .addAnnotatedClass(Book.class)
                    .buildSessionFactory();
            session = factory.openSession();
            tx = session.beginTransaction();
            session.save(member);
            tx.commit();
            factory.close();
            session.close();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    @Override
    public boolean memberLogin(int memberId, String password) {
        Member m = null;
        try {
            factory = new Configuration()
                    .configure("hiber.cfg.xml")
                    .addAnnotatedClass(Member.class)
                    .addAnnotatedClass(Book.class)
                    .buildSessionFactory();
            session = factory.openSession();
            m = session.find(Member.class, memberId);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        return m != null && m.getPassword().equals(password);
    }

    @Override
    public void issueBook(int memberId, int bookId) {
        try {
            if(factory == null || session == null){
                System.out.println("Login First!!"); return;
            }
            Member member = session.find(Member.class, memberId);
            if (member == null) {
                System.out.println("Not a registered member!!");
                return;
            }
            Book book = session.find(Book.class, bookId);
            if(book != null){
                if(book.getStatus().equals("Available")){
                    tx = session.beginTransaction();
                    book.setStatus("Issued");
                    session.update(book);
                    tx.commit();
                    System.out.println("Book issued successfully!!");
                }
                else System.out.println("Book currently unavailable!!");
            }
            else System.out.println("Book not found!!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    @Override
    public void returnBook(int memberId, int bookId){
        try{
            if (factory == null || session == null) {
                System.out.println("Login First!!");
                return;
            }
            Member member = session.find(Member.class, memberId);
            if(member == null){System.out.println("Not a registered member!!"); return;}
            Book book = session.find(Book.class, bookId);
            if(book != null){
                if(book.getStatus().equals("Issued")){
                    tx = session.beginTransaction();
                    book.setStatus("Available");
                    session.update(book);
                    tx.commit();
                    System.out.println("Book returned successfully!!");
                }
                else System.out.println("Book not issued!!");
            }
            else System.out.println("Book not found!!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    @Override
    public void searchBook(int memberId, int bookId){
        try {
            if (factory == null || session == null) {
                System.out.println("Login First!!");
                return;
            }
            Member member = session.find(Member.class, memberId);
            if (member == null) {
                System.out.println("Not a registered member!!");
                return;
            }
            Book book = session.find(Book.class, bookId);
            if (book != null) {
                System.out.println(book);
            } else
                System.out.println("Book not found!!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    @Override
    public void memberLogout(){
       if(factory != null && session != null){ 
        factory.close();
        session.close();
        System.out.println("Logged out successfully!!");
       }
       else System.out.println("Login first!!");
    }
}
