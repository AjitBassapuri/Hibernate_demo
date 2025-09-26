package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Configuration config=new Configuration();
        config.configure("hibernate.cfg.xml");
        config.addAnnotatedClass(Employee.class);
        SessionFactory factory=config.buildSessionFactory();
        Session session=factory.openSession();

        Transaction t=session.beginTransaction();
        Scanner scanner=new Scanner(System.in);
        String firstName=scanner.nextLine().trim();
        String lastName=scanner.nextLine().trim();
        Employee emp=new Employee(firstName,lastName);

        session.persist(emp);
        t.commit();
        session.close();


    }
    }
