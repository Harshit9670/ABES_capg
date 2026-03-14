package com.cg.client;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import com.cg.dao.*;
import com.cg.entity.*;

public class DaoClient {

    static OrderDao dao = new OrderDaoImpl();
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {

        String opt = null;

        do {

            System.out.println("1-ADD, 2--VIEW BY ORDER ID, 3--VIEW BY CUSTOMER NAME");

            int mtype = scan.nextInt();

            processMenu(mtype);

            System.out.println("press y to continue");

            opt = scan.next();

        } while(opt.equalsIgnoreCase("y"));

    }

    public static void processMenu(int mtype) {

        switch(mtype) {

        case 1:
            addOrder();
            break;

        case 2:
            viewOrderByOrderID();
            break;

        case 3:
            viewOrdersByCustName();
            break;

        default:
            System.out.println("Invalid option");
        }
    }

    public static void addOrder() {

        System.out.println("Enter Order Date (yyyy-mm-dd):");
        LocalDate date = LocalDate.parse(scan.next());

        System.out.println("Enter Order Amount:");
        double amt = scan.nextDouble();

        System.out.println("Enter Customer ID:");
        int cid = scan.nextInt();

        Order order = new Order();

        order.setOrder_date(date);
        order.setOrder_amt(amt);

        dao.addOrder(order, cid);
    }
    public static void viewOrderByOrderID() {

        System.out.println("Enter Order ID:");
        int id = scan.nextInt();

        Order order = dao.viewOrderById(id);

        if(order != null) {
            System.out.println("Order ID: " + order.getOrder_id());
            System.out.println("Order Amount: " + order.getOrder_amt());
            System.out.println("Order Date: " + order.getOrder_date());
            System.out.println("Customer ID: " + order.getCustomer().getCustomer_id());
            System.out.println("Customer ID: " + order.getCustomer().getCustomer_name());
        }
        else {
            System.out.println("Order Not Found");
        }
    }

    public static void viewOrdersByCustName() {

        System.out.println("Enter Customer Name:");
        String name = scan.next();

        List<Order> list = dao.viewOrdersByCustomerName(name);

        if(list.isEmpty()) {
            System.out.println("No orders found for this customer");
            return;
        }

        for(Order o : list) {

            System.out.println("Order ID: " + o.getOrder_id());
            System.out.println("Amount: " + o.getOrder_amt());
            System.out.println("Date: " + o.getOrder_date());
            System.out.println("-------------------");
        }
    }
}