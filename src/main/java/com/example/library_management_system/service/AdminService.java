package com.example.library_management_system.service;

import java.util.Scanner;

import com.example.library_management_system.dao.BookDao;
import com.example.library_management_system.model.Book;

public class AdminService {
    private BookDao bookDao;
    private Scanner sc;

    public AdminService(BookDao bookDao, Scanner sc) {
        this.bookDao = bookDao;
        this.sc = sc;
    }

    public void addBook() {
       

        System.out.print("Enter Book Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        System.out.print("Enter Price: ");
        double price = sc.nextDouble();

        Book book = new Book(name, author, price, "Available");

        bookDao.addBook(book);
    }

    public void removeBook() {
        System.out.print("Enter Book ID to Remove: ");
        int id = sc.nextInt();

        bookDao.removeBook(id);
    }

    public void updateBook(){
        System.out.println("Enter book Id to update:");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.println("Enter new book name:");
        String name = sc.nextLine();

        System.out.println("Enter new author name:");
        String author = sc.nextLine();

        System.out.println("Enter new price:");
        double price = sc.nextDouble();

        bookDao.updateBook(id, name, author, price);
    }

    public void searchBook() {
        System.out.print("Enter Book ID to Search: ");
        int id = sc.nextInt();

        Book book = bookDao.searchBook(id);

        if (book != null) {
            System.out.println(book);
        } else {
            System.out.println("Book Not Found");
        }
    }

    public void showAllBooks() {
        bookDao.showAllBooks();
    }


    
}
