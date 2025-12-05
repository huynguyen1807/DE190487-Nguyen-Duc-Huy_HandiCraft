/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.WishListDao;
import java.util.List;
import model.Products;
import model.Users;

/**
 *
 * @author doanc
 */
public class WishListService {
    private final WishListDao wishListDao;

    public WishListService() {
        this.wishListDao = new WishListDao();
    }
    public List<Products> getWishlistedProductIds(Users userId){
        return wishListDao.getWishlistedProductIds(userId);
    }
     public void insert(Users userId, Products productId){
         wishListDao.insert(userId, productId);
     }
     public void delete(Users userId, Products productId){
         wishListDao.delete(userId, productId);
     }
}
