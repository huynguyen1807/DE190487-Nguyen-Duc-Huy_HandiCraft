/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package service;

import model.ProductDetail;

/**
 *
 * @author doanc
 */
public interface IProductDetailService {
    public ProductDetail getProductById(int id);
     public void update(ProductDetail proDetailID);
}
