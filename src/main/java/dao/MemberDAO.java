package dao;

import entity.Member;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

public class MemberDAO {
    public void addMember(Member member) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(member);

        tx.commit();
        session.close();
    }

    public Member getMember(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        return session.get(Member.class, id);
    }
}
