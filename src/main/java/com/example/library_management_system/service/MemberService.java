package com.example.library_management_system.service;

import java.util.Scanner;

import com.example.library_management_system.dao.BookDao;
import com.example.library_management_system.dao.MemberDao;
import com.example.library_management_system.model.Book;
import com.example.library_management_system.model.Member;

public class MemberService {
    private MemberDao memberDao;
    private BookDao bookDao;
    private Scanner sc;

    public MemberService(MemberDao memberDao, BookDao bookDao, Scanner sc) {
        this.memberDao = memberDao;
        this.bookDao = bookDao;
        this.sc = sc;
    }

    public void registerMember(){
        System.out.println("Enter member name:");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.println("Enter phone number:");
        String phone = sc.nextLine();

        Member member = new Member(name, phone);
        memberDao.registerMember(member);
    }

    public void issueBook() {
        System.out.print("Enter Member ID: ");
        int memberId = sc.nextInt();

        if (memberDao.isMemberExists(memberId)) {
            System.out.print("Enter Book ID to Issue: ");
            int bookId = sc.nextInt();

            bookDao.issueBook(bookId);
        } else {
            System.out.println("Only Registered Members Can Issue Books");
        }
    }

    public void returnBook() {
        System.out.print("Enter Book ID to Return: ");
        int bookId = sc.nextInt();

        bookDao.returnBook(bookId);
    }

    public void searchBook() {
        System.out.print("Enter Book ID to Search: ");
        int bookId = sc.nextInt();

        Book book = bookDao.searchBook(bookId);

        if (book != null) {
            System.out.println(book);
        } else {
            System.out.println("Book Not Found");
        }
    }

    public void viewAvailableBooks() {
        bookDao.showAvailableBooks();
    }
    
}
