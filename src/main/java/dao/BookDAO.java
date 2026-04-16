package dao;

import entity.Book;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class BookDAO {

    public void addBook(Book book) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(book);

        tx.commit();
        session.close();
    }

    public Book getBook(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Book book = session.get(Book.class, id);

        session.close();

        return book;
    }

    public boolean updateBook(Book book) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Book existing = session.get(Book.class, book.getBookId());

        if (existing == null) {
            tx.commit();
            session.close();
            return false;
        }

        session.merge(book);

        tx.commit();
        session.close();

        return true;
    }

    public boolean deleteBook(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Book book = session.get(Book.class, id);

        if (book == null) {
            tx.commit();
            session.close();
            return false;
        }

        session.remove(book);

        tx.commit();
        session.close();
        return true;
    }
}