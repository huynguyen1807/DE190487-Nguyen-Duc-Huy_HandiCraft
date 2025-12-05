/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.util.Date;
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
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author doanc
 */
@Entity
@Table(name = "Products")
@NamedQueries({
    @NamedQuery(name = "Products.findAll", query = "SELECT p FROM Products p"),
    @NamedQuery(name = "Products.findByProductID", query = "SELECT p FROM Products p WHERE p.productID = :productID"),
    @NamedQuery(name = "Products.findByName", query = "SELECT p FROM Products p WHERE p.name = :name"),
    @NamedQuery(name = "Products.findByDescriptionSummary", query = "SELECT p FROM Products p WHERE p.descriptionSummary = :descriptionSummary"),
    @NamedQuery(name = "Products.findByDescriptonDetail", query = "SELECT p FROM Products p WHERE p.descriptonDetail = :descriptonDetail"),
    @NamedQuery(name = "Products.findByOrigin", query = "SELECT p FROM Products p WHERE p.origin = :origin"),
    @NamedQuery(name = "Products.findByImportDate", query = "SELECT p FROM Products p WHERE p.importDate = :importDate"),
    @NamedQuery(name = "Products.findByThunbnailImg", query = "SELECT p FROM Products p WHERE p.thunbnailImg = :thunbnailImg")})
public class Products implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "ProductID")
    private Integer productID;
    @Column(name = "Name")
    private String name;
    @Column(name = "Description_Summary")
    private String descriptionSummary;
    @Column(name = "Descripton_Detail")
    private String descriptonDetail;
    @Column(name = "Origin")
    private String origin;
    @Column(name = "Import_Date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date importDate;
    @Column(name = "Thunbnail_Img")
    private String thunbnailImg;
    @JoinColumn(name = "Category_id", referencedColumnName = "Category_id")
    @ManyToOne
    private Categories categoryid;
    @JoinColumn(name = "UserCode", referencedColumnName = "UserCode")
    @ManyToOne
    private Users userCode;
        @OneToMany(cascade = CascadeType.ALL, mappedBy = "productID")
    private List<ProductDetail> productDetailList;
    @OneToMany(mappedBy = "productID")
    private List<OrderDetails> orderDetailsList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "productID")
    private List<ShoppingCart> shoppingCartList;
    @OneToMany(mappedBy = "productID")
    private List<Feedback> feedbackList;

    public List<ProductDetail> getProductDetailList() {
        return productDetailList;
    }

    public void setProductDetailList(List<ProductDetail> productDetailList) {
        this.productDetailList = productDetailList;
    }

    public List<OrderDetails> getOrderDetailsList() {
        return orderDetailsList;
    }

    public void setOrderDetailsList(List<OrderDetails> orderDetailsList) {
        this.orderDetailsList = orderDetailsList;
    }

    public List<ShoppingCart> getShoppingCartList() {
        return shoppingCartList;
    }

    public void setShoppingCartList(List<ShoppingCart> shoppingCartList) {
        this.shoppingCartList = shoppingCartList;
    }

    public List<Feedback> getFeedbackList() {
        return feedbackList;
    }

    public void setFeedbackList(List<Feedback> feedbackList) {
        this.feedbackList = feedbackList;
    }

    public Products() {
    }

    public Products(Integer productID) {
        this.productID = productID;
    }

    public Integer getProductID() {
        return productID;
    }

    public void setProductID(Integer productID) {
        this.productID = productID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescriptionSummary() {
        return descriptionSummary;
    }

    public void setDescriptionSummary(String descriptionSummary) {
        this.descriptionSummary = descriptionSummary;
    }

    public String getDescriptonDetail() {
        return descriptonDetail;
    }

    public void setDescriptonDetail(String descriptonDetail) {
        this.descriptonDetail = descriptonDetail;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public Date getImportDate() {
        return importDate;
    }

    public void setImportDate(Date importDate) {
        this.importDate = importDate;
    }

    public String getThunbnailImg() {
        return thunbnailImg;
    }

    public void setThunbnailImg(String thunbnailImg) {
        this.thunbnailImg = thunbnailImg;
    }

    public Categories getCategoryid() {
        return categoryid;
    }

    public void setCategoryid(Categories categoryid) {
        this.categoryid = categoryid;
    }

    public Users getUserCode() {
        return userCode;
    }

    public void setUserCode(Users userCode) {
        this.userCode = userCode;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (productID != null ? productID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Products)) {
            return false;
        }
        Products other = (Products) object;
        if ((this.productID == null && other.productID != null) || (this.productID != null && !this.productID.equals(other.productID))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "model.Products[ productID=" + productID + " ]";
    }
    
}
