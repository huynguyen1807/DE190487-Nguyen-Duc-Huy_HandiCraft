/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.util.List;
import model.Orders;

/**
 *
 * @author HUNG
 */
public interface IOrderDao {
    List<Orders> getOrdersByUserID(int userId);
    Orders getOrderById(int orderId);
    List<Orders> getAllOrders();
    void insertOrder(Orders order);
    void updateOrder(Orders order);
    void deleteOrder(int orderId);
    List<Orders> getOrdersByPaymentStatus(String status);
    Orders getLatestOrder();
    public boolean updateOrderStatus(Orders order);
      public int insertOrderAndReturnId(Orders order);
    public int countOrders();
    public double calculateTotalRevenue() ;
}
