/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import model.Orders;
import model.Payments;

/**
 *
 * @author doanc
 */
public interface IPaymentService {
    public void createPayment(Payments payment);
    public List<Payments> getPaymentsByOrder(Orders order);
     public Payments getPaymentsByOrderID(int orderID);
     public void update(Payments payment);
}
