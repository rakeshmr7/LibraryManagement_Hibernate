package com.example;

import java.util.Scanner;

import com.example.dto.Book;
import com.example.dto.Member;
import com.example.serivce.AdminService;
import com.example.serivce.MemberService;

public class App 
{
    static Scanner s = new Scanner(System.in);
    static AdminService aSer = new AdminService();
    static MemberService mSer = new MemberService();
    public static void main( String[] args)
    {
        while(true){
            System.out.println("Main Menu\n1. Admin Login\n2. Member Login\n3. New Member Registration\n4. Exit\nEnter your choice: ");
            int ch = s.nextInt();
            if(ch == 1) adminLogin();
            else if(ch == 2) memberLogin();
            else if(ch == 3) registerMember();
            else if(ch == 4){
                System.out.println("Exiting..");
                System.exit(0);
            }
            else System.out.println("Invalid input");
        }
    }
    public static void adminLogin(){
        System.out.println("Enter Admin id: ");
        int adminId = s.nextInt();
        System.out.println("Enter password: ");
        s.nextLine();
        String password = s.nextLine();
        if(aSer.adminLogin(adminId, password)){
            adminMenu();
        }else System.out.println("Invalid credentials!!");
    }
    public static void adminMenu(){
        while(true){
            System.out.println("1. Add Book\n2. Remove Book\n3. Update Book\n4. Search Book\n5. Logout\nEnter your choice: ");
            int ch = s.nextInt();
            switch(ch){
                case 1:
                    System.out.println("Enter book name: ");
                    s.nextLine();
                    String bookName = s.nextLine();
                    System.out.println("Enter author name: ");
                    String authorName = s.nextLine();
                    System.out.println("Enter price: ");
                    double price = s.nextDouble();
                    System.out.println("Enter status(Available/Issued): ");
                    s.nextLine();
                    String status = s.nextLine();
                    Book book = new Book(bookName, authorName, price, status);
                    aSer.addBook(book);
                    break;
                case 2:
                    System.out.println("Enter book id: ");
                    int bookId = s.nextInt();
                    aSer.removeBook(bookId);
                    break;
                case 3:
                    System.out.println("Enter book id: ");
                    bookId = s.nextInt();
                    System.out.println("Enter book name: ");
                    s.nextLine();
                    bookName = s.nextLine();
                    System.out.println("Enter author name: ");
                    authorName = s.nextLine();
                    System.out.println("Enter price: ");
                    price = s.nextDouble();
                    System.out.println("Enter status(Available/Issued): ");
                    s.nextLine();
                    status = s.nextLine();
                    aSer.updateBook(bookId, bookName, authorName, price, status);
                    break;
                case 4:
                    System.out.println("Enter book id: ");
                    bookId = s.nextInt();
                    aSer.searchBook(bookId);
                    break;
                case 5:
                    aSer.adminLogout();
                    return;
                default:
                    System.out.println("Invalid input!!");
            }
        }
    }
    public static void registerMember(){
        s.nextLine();
        System.out.println("Enter name: ");
        String name = s.nextLine();
        System.out.println("Enter phone number: ");
        String number = s.nextLine();
        System.out.println("Enter password: ");
        String password = s.nextLine();
        Member member = new Member(name, number, password);
        mSer.registerMember(member);
        System.out.println("Member registered successfully!!");
    }
    public static void memberLogin(){
        System.out.println("Enter Member id: ");
        int memberId = s.nextInt();
        System.out.println("Enter password: ");
        s.nextLine();
        String password = s.nextLine();
        if (mSer.memberLogin(memberId, password)) {
            memberMenu();
        } else
            System.out.println("Invalid credentials!!");
    }
    public static void memberMenu(){
        while(true){
            System.out.println("1. Issue Book\n2. Return Book\n3. Search Book\n4. Logout\nEnter your choice: ");
            int ch = s.nextInt();
            switch(ch){
                case 1:
                    System.out.println("Enter member id: ");
                    int memberId = s.nextInt();
                    System.out.println("Enter book id: ");
                    int bookId = s.nextInt();
                    mSer.issueBook(memberId, bookId);
                    break;
                case 2:
                    System.out.println("Enter member id: ");
                    memberId = s.nextInt();
                    System.out.println("Enter book id: ");
                    bookId = s.nextInt();
                    mSer.returnBook(memberId, bookId);
                    break;
                case 3:
                    System.out.println("Enter member id: ");
                    memberId = s.nextInt();
                    System.out.println("Enter book id: ");
                    bookId = s.nextInt();
                    mSer.searchBook(memberId, bookId);
                    break;
                case 4:
                    mSer.memberLogout();
                    return;
                default:
                    System.out.println("Invalid input!!");
            }
        }
    }
}
