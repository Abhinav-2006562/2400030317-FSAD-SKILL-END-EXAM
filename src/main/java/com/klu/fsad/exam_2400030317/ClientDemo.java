package com.klu.fsad.exam_2400030317;

import java.util.Date;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.transaction.Transactional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ClientDemo implements CommandLineRunner
{
    @PersistenceContext
    private EntityManager entityManager;

    public static void main(String[] args) 
    {
        SpringApplication.run(ClientDemo.class, args);
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception 
    {
        Delivery d1 = new Delivery(101, "Amazon Delivery", new Date(), "Delivered", "Vijayawada", 1200.50);
        Delivery d2 = new Delivery(102, "Flipkart Delivery", new Date(), "Pending", "Guntur", 850.00);
        Delivery d3 = new Delivery(103, "Myntra Delivery", new Date(), "Shipped", "Hyderabad", 999.99);

        entityManager.persist(d1);
        entityManager.persist(d2);
        entityManager.persist(d3);

        System.out.println("Records Inserted Successfully");

        Query query = entityManager.createQuery("delete from Delivery d where d.id = ?1");
        query.setParameter(1, 102);

        int count = query.executeUpdate();

        System.out.println(count + " Record Deleted Successfully using HQL");
    }
}