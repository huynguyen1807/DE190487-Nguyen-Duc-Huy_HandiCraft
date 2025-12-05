package service;

import dao.OrderDao;
import java.util.List;
import model.Orders;

public class OrderService implements IOrderService {

    private OrderDao orderDao;

    public OrderService() {
        orderDao = new OrderDao();
    }

    @Override
    public Orders getOrderById(int orderId) {
        return orderDao.getOrderById(orderId);
    }

    @Override
    public List<Orders> getAllOrders() {
        return orderDao.getAllOrders();
    }

    @Override
    public void createOrder(Orders order) {
        orderDao.insertOrder(order);
    }

    @Override
    public void updateOrder(Orders order) {
        orderDao.updateOrder(order);
    }

    @Override
    public void deleteOrder(int orderId) {
        orderDao.deleteOrder(orderId);
    }

    @Override
    public List<Orders> getOrdersByPaymentStatus(String status) {
        return orderDao.getOrdersByPaymentStatus(status);
    }

    @Override
    public Orders getLatestOrder() {
        return orderDao.getLatestOrder();
    }

    @Override
    public List<Orders> getOrdersByUserID(int userId) {
        return orderDao.getOrdersByUserID(userId);
    }
    @Override
      public int insertOrderAndReturnId(Orders order){
          return orderDao.insertOrderAndReturnId(order);
      }
      @Override
    public boolean updateOrderStatus(Orders order){
          return orderDao.updateOrderStatus(order);
      }
    @Override
    public int countOrders(){
        return orderDao.countOrders();
    }
    @Override   
    public double calculateTotalRevenue() {
        return orderDao.calculateTotalRevenue();
    }
}
