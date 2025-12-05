/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.GenericDao;
import model.ProductDetail;

/**
 *
 * @author doanc
 */
public class ProductDetailService implements IProductDetailService{
    private final GenericDao<ProductDetail> genericDao;
    
    public ProductDetailService(){
        this.genericDao = new GenericDao<>(ProductDetail.class);
    }
    @Override
    public ProductDetail getProductById(int id) {
        return genericDao.find(id);
    }
    @Override
    public void update(ProductDetail proDetailID)
    {
         genericDao.update(proDetailID);
    }    
}
