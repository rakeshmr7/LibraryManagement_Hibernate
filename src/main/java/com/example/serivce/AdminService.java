package com.example.serivce;

import com.example.dao.AdminDao;
import com.example.dao.AdminDaoImpl;
import com.example.dto.Book;

public class AdminService {
    AdminDao dao = null;
    public AdminService(){
        dao = new AdminDaoImpl();
    }
    public boolean adminLogin(int adminId, String password){
        return dao.adminLogin(adminId, password);
    }
    public void addBook(Book book){
        dao.addBook(book);
    }
    public void removeBook(int bookId){
        dao.removeBook(bookId);
    }
    public void updateBook(int bookId, String bookName, String authorName, double price, String status){
        dao.updateBook(bookId, bookName, authorName, price, status);
    }
    public void searchBook(int bookId){
        dao.searchBook(bookId);
    }
    public void adminLogout(){
        dao.adminLogout();
    }
}
