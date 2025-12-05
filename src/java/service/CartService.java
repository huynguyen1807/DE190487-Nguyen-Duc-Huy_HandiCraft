/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.GenericDao;
import dao.ShoppingCartDao;
import java.util.List;
import model.ProductDetail;
import model.Products;
import model.ShoppingCart;
import model.Users;

/**
 *
 * @author doanc
 */
public class CartService implements ICartService {

    private final GenericDao<ShoppingCart> genericDao;
    private final ShoppingCartDao cartDao = new ShoppingCartDao();

    public CartService() {
        this.genericDao = new GenericDao<>(ShoppingCart.class);
    }

    @Override
    public List<ShoppingCart> getAllProducts() {
        return genericDao.findAll();
    }

    @Override
    public ShoppingCart getProductById(int id) {
        return genericDao.find(id);
    }

    @Override
    public void createCart(ShoppingCart cart) {
        genericDao.create(cart);
    }

    @Override
    public void updateCart(ShoppingCart cart) {
        genericDao.update(cart);
    }

    @Override
    public void deleteCart(int id) {
        genericDao.delete(id);
    }

    @Override
    public void deleteCartByUser(Users user) {
        cartDao.deleteCartByUser(user);
    }

    @Override
    public List<ShoppingCart> getCartItemsByUser(Users user) {
        return cartDao.findByUser(user);
    }

    @Override
    public ShoppingCart findExistingCartItem(Users user, Products product, ProductDetail detail) {
        return cartDao.findExistingCartItem(user, product, detail);
    }
}
