package com.example.dao;

import com.example.dto.Book;

public interface AdminDao {
    boolean adminLogin(int adminId, String password);
    void addBook(Book book);
    void removeBook(int bookId);
    void updateBook(int bookId, String bookName, String authorName, double price, String status);
    void searchBook(int bookId);
    void adminLogout();
}
