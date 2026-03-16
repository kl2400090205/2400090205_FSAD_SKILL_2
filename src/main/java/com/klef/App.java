package com.klef;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class App {

public static void main(String[] args) {

SessionFactory factory=new Configuration()
.configure("hibernate.cfg.xml")
.addAnnotatedClass(Student.class)
.buildSessionFactory();

Session session=factory.openSession();

/* INSERT */

Transaction tx=session.beginTransaction();

Student s1=new Student("Vinay","CSE",20);
Student s2=new Student("Rahul","ECE",21);
Student s3=new Student("Ankit","AI",22);

session.persist(s1);
session.persist(s2);
session.persist(s3);

tx.commit();

System.out.println("Students Inserted");

/* READ */

List<Student> list=session.createQuery("from Student",Student.class).getResultList();

for(Student s:list){
System.out.println(s);
}

/* UPDATE */

tx=session.beginTransaction();

Student st=session.get(Student.class,1);
st.setCourse("Data Science");

session.merge(st);

tx.commit();

System.out.println("Student Updated");

/* DELETE */

tx=session.beginTransaction();

Student del=session.get(Student.class,3);
session.remove(del);

tx.commit();

System.out.println("Student Deleted");

session.close();
factory.close();

}

}