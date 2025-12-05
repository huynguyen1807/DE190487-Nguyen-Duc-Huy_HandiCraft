/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.GenericDao;
import dao.OrderDetailDao;
import java.util.List;
import model.OrderDetails;
import model.Users;

/**
 *
 * @author doanc
 */
public class OrderDetailService {

    private final GenericDao<OrderDetails> genericDao;
    private final OrderDetailDao orderDetailDao;

    public OrderDetailService() {
        this.genericDao = new GenericDao<>(OrderDetails.class);
        this.orderDetailDao = new OrderDetailDao();
    }

    public void insert(OrderDetails orderDetails) {
        genericDao.create(orderDetails);
    }

    public List<OrderDetails> findAll() {
        return genericDao.findAll();
    }

    public List<OrderDetails> getOrderDetailsByUser(Users user) {
        return orderDetailDao.getOrderDetailsByUser(user);
    }

    public List<OrderDetails> getOrderDetailsByOrderId(int orderId) {
        return orderDetailDao.findByOrderId(orderId);
    }
    
    public List<OrderDetails> findOrderDetailsByOwnerUserCode(Users userCode){
        return orderDetailDao.findOrderDetailsByOwnerUserCode(userCode);
    }
    
    public OrderDetails find(int id) {
        return genericDao.find(id); // delegate to your generic DAO
    }
    public void update(OrderDetails od ){
        genericDao.update(od);
    }
}
