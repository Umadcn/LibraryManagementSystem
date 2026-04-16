package controller;

import entity.Book;
import entity.Member;
import service.LibraryService;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryService service = new LibraryService();

        while (true) {
            System.out.println("\nLibrary Management System");
            System.out.println("1. Admin Login");
            System.out.println("2. Member Login");
            System.out.println("3. Register Member");
            System.out.println("4. Exit");
            System.out.println("Enter the option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    adminMenu(sc, service);
                    break;

                case 2:
                    memberMenu(sc, service);
                    break;

                case 3:
                    Member m = new Member();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    m.setMemberName(sc.nextLine());
                    System.out.print("Enter Phone: ");
                    m.setPhoneNumber(sc.nextLine());

                    service.registerMember(m);
                    System.out.print("Member added successfully ");

                    break;

                case 4:
                    System.exit(0);
            }
        }
    }

    static void adminMenu(Scanner sc, LibraryService service) {
        while (true) {
            System.out.println("\n1. Add Book\n2. Remove Book\n3. Update Book\n4. Search Book\n5. Logout");
            int ch = sc.nextInt();

            if (ch == 1) {
                Book b = new Book();
                sc.nextLine();
                System.out.print("Name: ");
                b.setBookName(sc.nextLine());
                System.out.print("Author: ");
                b.setAuthorName(sc.nextLine());
                System.out.print("Price: ");
                b.setPrice(sc.nextDouble());

                service.addBook(b);
                System.out.print("Book added successfully ");

            } else if (ch == 2) {
                System.out.print("Enter ID: ");
                service.removeBook(sc.nextInt());
            }else if(ch ==3){
                System.out.print("Enter Book ID: ");
                int id = sc.nextInt();

                System.out.print("Enter New Price: ");
                double price = sc.nextDouble();

                service.updateBookPrice(id, price);
                break;
            }else if(ch ==4){
                System.out.print("Enter Book ID: ");
                int id = sc.nextInt();

                Book book = service.searchBook(id);

                if (book != null) {
                    System.out.println("Book ID: " + book.getBookId());
                    System.out.println("Name: " + book.getBookName());
                    System.out.println("Author: " + book.getAuthorName());
                    System.out.println("Price: " + book.getPrice());
                    System.out.println("Status: " + book.getStatus());
                }
            }else break;
        }
    }

    static void memberMenu(Scanner sc, LibraryService service) {

        System.out.print("Enter Member ID: ");
        int memberId = sc.nextInt();

        Member member = service.validateMember(memberId);

        if (member == null) {
            return;
        }

        System.out.println("Welcome " + member.getMemberName());
        while (true) {
            System.out.println("\n1. Issue Book\n2. Return Book\n3. Logout");
            int ch = sc.nextInt();

            if (ch == 1) {
                System.out.print("Enter Book ID: ");
                boolean result = service.issueBook(memberId, sc.nextInt());
                System.out.println(result ? "Issued!" : "Failed!");

            } else if (ch == 2) {
                System.out.print("Enter Book ID: ");
                service.returnBook(sc.nextInt());
            } else break;
        }
    }
}