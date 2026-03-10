package com.klef.fsad.exam.HibernateTransport;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.List;

public class ClientDemo {

public static void main(String[] args) {

SessionFactory sf=new Configuration().configure().buildSessionFactory();
Session s=sf.openSession();
Transaction tx=s.beginTransaction();

Transport t=new Transport();
t.name="Bus";
t.date="10-03-2026";
t.status="Running";

s.save(t);
tx.commit();

Query q=s.createQuery("from Transport t where 1=:x",Transport.class);
q.setParameter("x",1);

List<Transport> list=q.list();

for(Transport tr:list)
System.out.println(tr.id+" "+tr.name+" "+tr.status);

s.close();
}
}