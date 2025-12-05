/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.GenericDao;
import dao.PaymentDao;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import model.Orders;
import model.Payments;

/**
 *
 * @author doanc
 */
public class PaymentService implements IPaymentService{
    private final GenericDao<Payments> genericDao;
    private final PaymentDao paymentDao;
    public PaymentService() {
        this.genericDao = new GenericDao<>(Payments.class);
        this.paymentDao = new PaymentDao();
    }
    @Override
    public void createPayment(Payments payment) {
        genericDao.create(payment);
    }
    @Override
    public List<Payments> getPaymentsByOrder(Orders order){
        return  paymentDao.getPaymentsByOrder(order);
    }
    @Override
     public Payments getPaymentsByOrderID(int orderID){
         return paymentDao.getPaymentsByOrderID(orderID);
     }
     @Override
     public void update(Payments payment){
         genericDao.update(payment);
     }
}
