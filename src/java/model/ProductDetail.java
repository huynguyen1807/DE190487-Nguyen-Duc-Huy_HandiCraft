/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 *
 * @author doanc
 */
@Entity
@Table(name = "ProductDetail")
@NamedQueries({
    @NamedQuery(name = "ProductDetail.findAll", query = "SELECT p FROM ProductDetail p"),
    @NamedQuery(name = "ProductDetail.findByProductDetailID", query = "SELECT p FROM ProductDetail p WHERE p.productDetailID = :productDetailID"),
    @NamedQuery(name = "ProductDetail.findBySize", query = "SELECT p FROM ProductDetail p WHERE p.size = :size"),
    @NamedQuery(name = "ProductDetail.findByColor", query = "SELECT p FROM ProductDetail p WHERE p.color = :color"),
    @NamedQuery(name = "ProductDetail.findByStock", query = "SELECT p FROM ProductDetail p WHERE p.stock = :stock"),
    @NamedQuery(name = "ProductDetail.findByPrice", query = "SELECT p FROM ProductDetail p WHERE p.price = :price"),
    @NamedQuery(name = "ProductDetail.findByProductImg", query = "SELECT p FROM ProductDetail p WHERE p.productImg = :productImg"),
    @NamedQuery(name = "ProductDetail.findByStatus", query = "SELECT p FROM ProductDetail p WHERE p.status = :status")})
public class ProductDetail implements Serializable {

    @OneToMany(mappedBy = "productDetailID")
    private List<OrderDetails> orderDetailsList;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "productDetailID")
    private Collection<ShoppingCart> shoppingCartCollection;

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ProductDetailID")
    private Integer productDetailID;
    @Column(name = "Size")
    private String size;
    @Column(name = "Color")
    private String color;
    @Column(name = "Stock")
    private Integer stock;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "Price")
    private BigDecimal price;
    @Column(name = "Product_Img")
    private String productImg;
    @Column(name = "Status")
    private Boolean status;
    @JoinColumn(name = "ProductID", referencedColumnName = "ProductID")
    @ManyToOne(optional = false)
    private Products productID;

    public ProductDetail() {
    }

    public ProductDetail(Integer productDetailID) {
        this.productDetailID = productDetailID;
    }

    public Integer getProductDetailID() {
        return productDetailID;
    }

    public void setProductDetailID(Integer productDetailID) {
        this.productDetailID = productDetailID;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public String getProductImg() {
        return productImg;
    }

    public void setProductImg(String productImg) {
        this.productImg = productImg;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public Products getProductID() {
        return productID;
    }

    public void setProductID(Products productID) {
        this.productID = productID;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (productDetailID != null ? productDetailID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ProductDetail)) {
            return false;
        }
        ProductDetail other = (ProductDetail) object;
        if ((this.productDetailID == null && other.productDetailID != null) || (this.productDetailID != null && !this.productDetailID.equals(other.productDetailID))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "model.ProductDetail[ productDetailID=" + productDetailID + " ]";
    }

    public Collection<ShoppingCart> getShoppingCartCollection() {
        return shoppingCartCollection;
    }

    public void setShoppingCartCollection(Collection<ShoppingCart> shoppingCartCollection) {
        this.shoppingCartCollection = shoppingCartCollection;
    }

    public List<OrderDetails> getOrderDetailsList() {
        return orderDetailsList;
    }

    public void setOrderDetailsList(List<OrderDetails> orderDetailsList) {
        this.orderDetailsList = orderDetailsList;
    }
    
}
