package com.example.service;

import com.example.entity.Account;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BankingService {
    private static SessionFactory factory = new Configuration().configure().buildSessionFactory();

    @Transactional
    public void transferMoney(int fromId, int toId, double amount) throws Exception {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Account from = session.get(Account.class, fromId);
        Account to = session.get(Account.class, toId);

        if(from.getBalance() < amount) throw new Exception("Insufficient balance");

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        session.update(from);
        session.update(to);
        tx.commit();
        session.close();
    }
}