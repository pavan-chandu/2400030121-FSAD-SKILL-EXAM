package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
public static void main(String[] args)
{

SessionFactory sf = new Configuration().configure().buildSessionFactory();
Session s = sf.openSession();
Transaction t = s.beginTransaction();

Restaurant r = new Restaurant();
r.setId(1);
r.setName("ABC Hotel");
r.setDate("11-03-2026");
r.setStatus("Open");

s.save(r);
t.commit();

Transaction t2 = s.beginTransaction();

Query<?> q = s.createQuery("update Restaurant set name=:n,status=:st where id=:i");
q.setParameter("n","XYZ Hotel");
q.setParameter("st","Closed");
q.setParameter("i",1);

q.executeUpdate();
t2.commit();

s.close();
}
}