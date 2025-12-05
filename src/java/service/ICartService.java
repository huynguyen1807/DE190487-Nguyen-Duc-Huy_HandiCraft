/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package service;

import java.util.List;
import model.ProductDetail;
import model.Products;
import model.ShoppingCart;
import model.Users;

/**
 *
 * @author doanc
 */
public interface ICartService {
    public List<ShoppingCart> getAllProducts();
    public ShoppingCart getProductById(int id);
    public void createCart(ShoppingCart cart);
    public void updateCart(ShoppingCart cart);
    public void deleteCart(int id);
    public List<ShoppingCart> getCartItemsByUser(Users user);
    public ShoppingCart findExistingCartItem(Users user, Products product, ProductDetail detail);
    public void deleteCartByUser(Users user);
}
