/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 *
 * @author doanc
 */
@Entity
@Table(name = "OrderServices")
@NamedQueries({
    @NamedQuery(name = "OrderServices.findAll", query = "SELECT o FROM OrderServices o"),
    @NamedQuery(name = "OrderServices.findByOrderServiceID", query = "SELECT o FROM OrderServices o WHERE o.orderServiceID = :orderServiceID")})
public class OrderServices implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "OrderServiceID")
    private Integer orderServiceID;
    @JoinColumn(name = "OrderID", referencedColumnName = "OrderID")
    @ManyToOne(optional = false)
    private Orders orderID;
    @JoinColumn(name = "ServiceID", referencedColumnName = "ServiceID")
    @ManyToOne(optional = false)
    private Services serviceID;

    public OrderServices() {
    }

    public OrderServices(Integer orderServiceID) {
        this.orderServiceID = orderServiceID;
    }

    public Integer getOrderServiceID() {
        return orderServiceID;
    }

    public void setOrderServiceID(Integer orderServiceID) {
        this.orderServiceID = orderServiceID;
    }

    public Orders getOrderID() {
        return orderID;
    }

    public void setOrderID(Orders orderID) {
        this.orderID = orderID;
    }

    public Services getServiceID() {
        return serviceID;
    }

    public void setServiceID(Services serviceID) {
        this.serviceID = serviceID;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (orderServiceID != null ? orderServiceID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof OrderServices)) {
            return false;
        }
        OrderServices other = (OrderServices) object;
        if ((this.orderServiceID == null && other.orderServiceID != null) || (this.orderServiceID != null && !this.orderServiceID.equals(other.orderServiceID))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "model.OrderServices[ orderServiceID=" + orderServiceID + " ]";
    }
    
}
