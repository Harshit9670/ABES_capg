package com.cg.dao;

import java.util.List;
import com.cg.entity.Order;

public interface OrderDao {

	void addOrder(Order order, int custId);
    Order viewOrderById(int orderId);

    List<Order> viewOrdersByCustomerName(String name);
}