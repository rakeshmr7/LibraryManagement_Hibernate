package com.example.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.dto.Admin;
import com.example.dto.Book;


public class AdminDaoImpl implements AdminDao{
    SessionFactory factory;
    Session session;
    Transaction tx;

    public AdminDaoImpl(){
       
    }

    @Override
    public boolean adminLogin(int adminId, String password){
        Admin a = null;
        try{
            factory = new Configuration()
                    .configure("hiber.cfg.xml")
                    .addAnnotatedClass(Admin.class)
                    .addAnnotatedClass(Book.class)
                    .buildSessionFactory();
            session = factory.openSession();
            a = session.find(Admin.class, adminId);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return a != null && a.getPassword().equals(password);
    }
    
    @Override
    public void addBook(Book book){
        try{
            if(factory == null || session == null){
                System.out.println("Login First!!"); return;
            }
            tx = session.beginTransaction();
            session.save(book);
            tx.commit();
            System.out.println("Book added successfully!!");
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    @Override
    public void removeBook(int bookId){
        try{
            if (factory == null || session == null) {
                System.out.println("Login First!!");
                return;
            }
            Book book = session.find(Book.class, bookId);
            if(book != null){
                tx = session.beginTransaction();
                session.delete(book);
                tx.commit();
            }
            else    System.out.println("Book not found!!");
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    @Override
    public void updateBook(int bookId, 
            String bookName, String authorName, double price, String status){
        try{
            if (factory == null || session == null) {
                System.out.println("Login First!!");
                return;
            }
            Book book = session.find(Book.class, bookId);
            if (book != null) {
                tx = session.beginTransaction();
                book.setBookName(bookName);
                book.setAuthorName(authorName);
                book.setStatus(status);
                session.update(book);
                tx.commit();
                System.out.println("Book updated successfully!!");
            } else
                System.out.println("Book not found!!");
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    @Override
    public void searchBook(int bookId){
        try{
            if (factory == null || session == null) {
                System.out.println("Login First!!");
                return;
            }
            Book book = session.find(Book.class, bookId);
            if (book != null) {
                System.out.println(book);
            } else
                System.out.println("Book not found!!");
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    @Override
    public void adminLogout(){
        if (factory != null && session != null) {
            factory.close();
            session.close();
            System.out.println("Logged out successfully!!");
        } else
            System.out.println("Login first!!");
    }
}
