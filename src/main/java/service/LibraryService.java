package service;

import dao.BookDAO;
import dao.MemberDAO;
import entity.Book;
import entity.Member;

public class LibraryService {

    BookDAO bookDAO = new BookDAO();
    MemberDAO memberDAO = new MemberDAO();

    public void addBook(Book book) {
        book.setStatus("Available");
        bookDAO.addBook(book);
    }

    public void removeBook(int id) {
        if (!bookDAO.deleteBook(id)) {
            System.out.println("Book not found");
        }else{
            System.out.println("Book deleted successfully");

        }
    }

    public Book searchBook(int id) {
        Book book = bookDAO.getBook(id);

        if (book == null) {
            System.out.println("Book not found");
            return null;
        }

        return book;
    }

    public void registerMember(Member member) {
        memberDAO.addMember(member);
    }

    public Member validateMember(int memberId) {
        Member member = memberDAO.getMember(memberId);

        if (member == null) {
            System.out.println("Member not found. Please register first.");
            return null;
        }

        return member;
    }

    public boolean issueBook(int memberId, int bookId) {
        Member member = memberDAO.getMember(memberId);
        if (member == null) {
            System.out.println("Not a registered member");
            return false;
        }

        Book book = bookDAO.getBook(bookId);
        if (book != null && book.getStatus().equals("Available")) {
            book.setStatus("Issued");
            bookDAO.updateBook(book);
            return true;
        }

        return false;
    }

    public void updateBookPrice(int bookId, double newPrice) {

        Book book = bookDAO.getBook(bookId);

        if (book == null) {
            System.out.println("Book not found");
            return;
        }

        if (newPrice <= 0) {
            System.out.println("Invalid price");
            return;
        }

        book.setPrice(newPrice);

        bookDAO.updateBook(book);

        System.out.println("Price updated successfully");
    }

    public void returnBook(int bookId) {
        Book book = bookDAO.getBook(bookId);
        if (book == null) {
            System.out.println("This book is not registered");
        }else if(book.getStatus().equalsIgnoreCase("Available")){
            System.out.println("Book is not issued at all");
        }
        else{
            book.setStatus("Available");
            bookDAO.updateBook(book);
            System.out.println("Book returned successfully");
        }
    }
}