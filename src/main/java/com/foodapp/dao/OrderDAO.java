package com.foodapp.dao;

import java.util.List;

import com.foodapp.model.Cart;
import com.foodapp.model.Order;

public interface OrderDAO {

    int addOrder(Order order);

    List<Order> getOrdersByUserId(int userId);


	void placeOrder(Integer userId, Cart cart, String paymentMode);
}
