package com.example.HibernateOnetoMany;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.example.onetomany.entity.Department;
import com.example.onetomany.entity.Employee;

public class App {

    public static void main(String[] args) {

        SessionFactory factory =
                new Configuration().configure().buildSessionFactory();

        Session session = factory.openSession();
        session.beginTransaction();

        Department d = new Department();
        d.setName("IT");

        Employee e1 = new Employee();
        e1.setName("Vinay");
        e1.setDepartment(d);

        Employee e2 = new Employee();
        e2.setName("Rahul");
        e2.setDepartment(d);

        session.save(d);
        session.save(e1);
        session.save(e2);

        session.getTransaction().commit();

        session.close();
        factory.close();

        System.out.println("One-to-Many mapping executed successfully ✅");
    }
}
