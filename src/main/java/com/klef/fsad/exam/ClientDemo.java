package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class ClientDemo {

    public static void main(String[] args) {
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        configuration.addAnnotatedClass(Project.class);

        try (SessionFactory sessionFactory = configuration.buildSessionFactory()) {
            insertSampleProjects(sessionFactory);
            displayAllProjects(sessionFactory);
        }
    }

    private static void insertSampleProjects(SessionFactory sessionFactory) {
        List<Project> sampleProjects = Arrays.asList(
                new Project("akhil", "Student record for Ram", LocalDate.now(), "OPEN"),
                new Project("anu", "Student record for Rahul", LocalDate.now(), "OPEN"),
                new Project("raj", "Student record for Varun", LocalDate.now(), "OPEN"),
                new Project("giri", "Student record for Tarun", LocalDate.now(), "OPEN")
        );

        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            for (Project project : sampleProjects) {
                session.save(project);
            }
            transaction.commit();
            System.out.println("Inserted sample project records for Ram, Rahul, Varun, and Tarun.");
        }
    }

    private static void displayAllProjects(SessionFactory sessionFactory) {
        try (Session session = sessionFactory.openSession()) {
            List<Project> projects = session.createQuery("from Project", Project.class).list();
            System.out.println("\nAll project records:");
            System.out.println("ID | Name | Description | Date | Status");
            System.out.println("-------------------------------------------------------------");
            for (Project project : projects) {
                System.out.printf("%d | %s | %s | %s | %s\n",
                        project.getId(),
                        project.getName(),
                        project.getDescription(),
                        project.getDate(),
                        project.getStatus());
            }
        }
    }
}
