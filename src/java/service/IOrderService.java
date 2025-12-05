package service;

import java.util.List;
import model.Orders;

public interface IOrderService {

    Orders getOrderById(int orderId);

    List<Orders> getAllOrders();

    void createOrder(Orders order);

    void updateOrder(Orders order);

    void deleteOrder(int orderId);

    List<Orders> getOrdersByPaymentStatus(String status);

    Orders getLatestOrder();

    List<Orders> getOrdersByUserID(int userId);

    public int insertOrderAndReturnId(Orders order);

    public boolean updateOrderStatus(Orders order);

    public int countOrders();

    public double calculateTotalRevenue();

}
