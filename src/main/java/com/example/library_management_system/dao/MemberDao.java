package com.example.library_management_system.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.example.library_management_system.model.Member;

public class MemberDao {
    private SessionFactory sessionFactory;

    public MemberDao(SessionFactory sessionFactory){
        this.sessionFactory = sessionFactory;
    }

    public void registerMember(Member member) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        session.save(member);
        tx.commit();
        session.close();

        System.out.println("Member Registered Successfully");
    }

    public Member searchMember(int memberId) {
        Session session = sessionFactory.openSession();

        Member member = session.get(Member.class, memberId);

        session.close();
        return member;
    }

    public boolean isMemberExists(int memberId) {
        Session session = sessionFactory.openSession();

        Member member = session.get(Member.class, memberId);

        session.close();

        return member != null;
    }

    public void showAllMembers() {
        Session session = sessionFactory.openSession();

        List<Member> members = session.createQuery("from Member", Member.class).list();

        if (members.isEmpty()) {
            System.out.println("No Members Found");
        } else {
            for (Member member : members) {
                System.out.println(member);
            }
        }

        session.close();
    }
}
