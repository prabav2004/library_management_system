package com.example.library_management_system.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.example.library_management_system.model.Book;

public class BookDao {
    private SessionFactory sessionFactory;

    public BookDao(SessionFactory sessionFactory){
        this.sessionFactory = sessionFactory;
    }

    public void addBook(Book book){
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        session.save(book);
        tx.commit();

        session.close();

        System.out.println("Book added successfully: "+book);
    }

    public Book searchBook(int bookId){
        Session session = sessionFactory.openSession();
        Book book = session.get(Book.class,bookId);

        session.close();
        return book;
    }

    public void removeBook(int bookId){
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        Book book = session.get(Book.class,bookId);

        if(book!=null){
            session.delete(book);
            tx.commit();
            System.out.println("book removed successfully");
        }
        else{
            System.out.println("Book not found");
        }
        session.close();

    }

    public void updateBook(int bookId, String bookName, String authorName, double price){
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        Book book = session.get(Book.class,bookId);

        if(book!=null){
            book.setBookName(bookName);
            book.setAuthorName(authorName);
            book.setPrice(price);

            session.update(book);
            tx.commit();
            System.out.println("book updated successfully");
        }
        else{
            System.out.println("Book not found");
        }
        session.close();

    }

    public void showAllBooks(){
        Session session = sessionFactory.openSession();

        List<Book> books = session.createQuery("from Book",Book.class).list();
        for(Book book : books){
            System.out.println(book);
        }
        session.close();

    }

    public void showAvailableBooks() {
        Session session = sessionFactory.openSession();

        List<Book> books = session.createQuery(
                "from Book where status='Available'", Book.class).list();

        if (books.isEmpty()) {
            System.out.println("No Available Books");
        } else {
            for (Book book : books) {
                System.out.println(book);
                System.out.println("------------------------");
            }
        }

        session.close();
    }

    public void issueBook(int bookId) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        Book book = session.get(Book.class, bookId);

        if (book != null && book.getStatus().equalsIgnoreCase("Available")) {
            book.setStatus("Issued");
            session.update(book);
            tx.commit();

            System.out.println("Book Issued Successfully");
        } else {
            System.out.println("Book Not Available");
        }

        session.close();
    }

    public void returnBook(int bookId) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        Book book = session.get(Book.class, bookId);

        if (book != null) {
            book.setStatus("Available");
            session.update(book);
            tx.commit();

            System.out.println("Book Returned Successfully");
        } else {
            System.out.println("Book Not Found");
        }

        session.close();
    }


}
