package com.cg.dao;

import java.util.List;

import com.cg.entity.Customer;
import com.cg.entity.Order;

import jakarta.persistence.*;

public class OrderDaoImpl implements OrderDao {

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("abes");

    @Override
    public void addOrder(Order order, int custId) {

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();

        Customer cust = em.find(Customer.class, custId);

        order.setCustomer(cust);

        em.persist(order);

        tx.commit();

        em.close();

        System.out.println("Order Added Successfully");
    }

    @Override
    public Order viewOrderById(int orderId) {

        EntityManager em = emf.createEntityManager();

        Order order = em.find(Order.class, orderId);

        em.close();
        return order;
    }

    @Override
    public List<Order> viewOrdersByCustomerName(String name) {

        EntityManager em = emf.createEntityManager();

        String jpql = "select o from Order o where o.customer.customer_name=:name";

        TypedQuery<Order> q = em.createQuery(jpql, Order.class);
        q.setParameter("name", name);

        List<Order> list = q.getResultList();

        em.close();

        return list;
    }
}