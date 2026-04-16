package com.example.library_management_system;

import java.util.Scanner;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.library_management_system.dao.BookDao;
import com.example.library_management_system.dao.MemberDao;
import com.example.library_management_system.model.Book;
import com.example.library_management_system.model.Member;
import com.example.library_management_system.service.AdminService;
import com.example.library_management_system.service.MemberService;

@SpringBootApplication
public class LibraryManagementSystemApplication {

	public static void main(String[] args) {
		SessionFactory sessionFactory = new Configuration()
                .configure("hiber.cfg.xml")
                .addAnnotatedClass(Book.class)
                .addAnnotatedClass(Member.class)
                .buildSessionFactory();

		BookDao bookDao = new BookDao(sessionFactory);
		MemberDao memberDao = new MemberDao(sessionFactory);

		Scanner sc = new Scanner(System.in);
		AdminService adminService = new AdminService(bookDao, sc);
		MemberService memberService = new MemberService(memberDao, bookDao, sc);

		int choice;

		do{
			System.out.println("Library Management System");
			 System.out.println("1. Admin Login");
            System.out.println("2. Member Login");
            System.out.println("3. New Member Registration");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

			switch(choice){
				case 1:
					 sc.nextLine();

                    System.out.print("Enter Admin Username: ");
                    String username = sc.nextLine();

                    System.out.print("Enter Admin Password: ");
                    String password = sc.nextLine();

					if (username.equals("admin") && password.equals("admin123")){
						int adminChoice;

                        do {
                            System.out.println("\n===== Admin Menu =====");
                            System.out.println("1. Add Book");
                            System.out.println("2. Remove Book");
                            System.out.println("3. Update Book");
                            System.out.println("4. Search Book");
                            System.out.println("5. Show All Books");
                            System.out.println("6. Logout");
                            System.out.print("Enter Choice: ");
                            adminChoice = sc.nextInt();

							switch(adminChoice){
								case 1:
									adminService.addBook();
									break;
								case 2:
									adminService.removeBook();
									break;
								case 3:
									adminService.updateBook();
									break;
								case 4:
									adminService.searchBook();
									break;
								case 5:
									adminService.showAllBooks();
									break;
								case 6:
									System.out.println("Admin Logged Out");
									break;
								default:
									System.out.println("Invalid Choice");


							}
						}while(adminChoice!=6);
					}
					else{
						System.out.println("Invalid Admin Credentials");
					}
					break;
				case 2:
					System.out.print("Enter Member ID: ");
                    int memberId = sc.nextInt();

					if (memberDao.isMemberExists(memberId)) {

                        int memberChoice;

                        do {
                            System.out.println("\n===== Member Menu =====");
                            System.out.println("1. Issue Book");
                            System.out.println("2. Return Book");
                            System.out.println("3. Search Book");
                            System.out.println("4. View Available Books");
                            System.out.println("5. Logout");
                            System.out.print("Enter Choice: ");
                            memberChoice = sc.nextInt();

                            switch (memberChoice) {
                                case 1:
                                    memberService.issueBook();
                                    break;

                                case 2:
                                    memberService.returnBook();
                                    break;

                                case 3:
                                    memberService.searchBook();
                                    break;

                                case 4:
                                    memberService.viewAvailableBooks();
                                    break;

                                case 5:
                                    System.out.println("Member Logged Out");
                                    break;

                                default:
                                    System.out.println("Invalid Choice");
                            }

                        } while (memberChoice != 5);
					}
					else{
						System.out.println("Member Not Found. Please Register First.");
					}
					break;
				case 3:
					memberService.registerMember();
                    break;

                case 4:
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
				

			}

		}while(choice!=4);

		sessionFactory.close();
        sc.close();
	}

}
