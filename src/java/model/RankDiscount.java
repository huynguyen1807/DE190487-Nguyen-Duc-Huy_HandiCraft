/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.math.BigDecimal;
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
@Table(name = "RankDiscount")
@NamedQueries({
    @NamedQuery(name = "RankDiscount.findAll", query = "SELECT r FROM RankDiscount r"),
    @NamedQuery(name = "RankDiscount.findByRankDiscountID", query = "SELECT r FROM RankDiscount r WHERE r.rankDiscountID = :rankDiscountID"),
    @NamedQuery(name = "RankDiscount.findByPercentage", query = "SELECT r FROM RankDiscount r WHERE r.percentage = :percentage")})
public class RankDiscount implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "RankDiscountID")
    private Integer rankDiscountID;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "Percentage")
    private BigDecimal percentage;
    @JoinColumn(name = "RankID", referencedColumnName = "RankID")
    @ManyToOne
    private Rank rankID;

    public RankDiscount() {
    }

    public RankDiscount(Integer rankDiscountID) {
        this.rankDiscountID = rankDiscountID;
    }

    public RankDiscount(Integer rankDiscountID, BigDecimal percentage) {
        this.rankDiscountID = rankDiscountID;
        this.percentage = percentage;
    }

    public Integer getRankDiscountID() {
        return rankDiscountID;
    }

    public void setRankDiscountID(Integer rankDiscountID) {
        this.rankDiscountID = rankDiscountID;
    }

    public BigDecimal getPercentage() {
        return percentage;
    }

    public void setPercentage(BigDecimal percentage) {
        this.percentage = percentage;
    }

    public Rank getRankID() {
        return rankID;
    }

    public void setRankID(Rank rankID) {
        this.rankID = rankID;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (rankDiscountID != null ? rankDiscountID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof RankDiscount)) {
            return false;
        }
        RankDiscount other = (RankDiscount) object;
        if ((this.rankDiscountID == null && other.rankDiscountID != null) || (this.rankDiscountID != null && !this.rankDiscountID.equals(other.rankDiscountID))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "model.RankDiscount[ rankDiscountID=" + rankDiscountID + " ]";
    }
    
}
