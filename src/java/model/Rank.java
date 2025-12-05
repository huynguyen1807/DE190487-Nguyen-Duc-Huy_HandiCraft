/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 *
 * @author doanc
 */
@Entity
@Table(name = "Rank")
@NamedQueries({
    @NamedQuery(name = "Rank.findAll", query = "SELECT r FROM Rank r"),
    @NamedQuery(name = "Rank.findByRankID", query = "SELECT r FROM Rank r WHERE r.rankID = :rankID"),
    @NamedQuery(name = "Rank.findByRankName", query = "SELECT r FROM Rank r WHERE r.rankName = :rankName"),
    @NamedQuery(name = "Rank.findByMinSpending", query = "SELECT r FROM Rank r WHERE r.minSpending = :minSpending")})
public class Rank implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "RankID")
    private Integer rankID;
    @Column(name = "RankName")
    private String rankName;
    @Lob
    @Column(name = "Benefits")
    private String benefits;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "MinSpending")
    private BigDecimal minSpending;
    @OneToMany(mappedBy = "rankID")
    private List<Users> usersList;
    @OneToMany(mappedBy = "rankID")
    private List<RankDiscount> rankDiscountList;

    public Rank() {
    }

    public Rank(Integer rankID) {
        this.rankID = rankID;
    }

    public Integer getRankID() {
        return rankID;
    }

    public void setRankID(Integer rankID) {
        this.rankID = rankID;
    }

    public String getRankName() {
        return rankName;
    }

    public void setRankName(String rankName) {
        this.rankName = rankName;
    }

    public String getBenefits() {
        return benefits;
    }

    public void setBenefits(String benefits) {
        this.benefits = benefits;
    }

    public BigDecimal getMinSpending() {
        return minSpending;
    }

    public void setMinSpending(BigDecimal minSpending) {
        this.minSpending = minSpending;
    }

    public List<Users> getUsersList() {
        return usersList;
    }

    public void setUsersList(List<Users> usersList) {
        this.usersList = usersList;
    }

    public List<RankDiscount> getRankDiscountList() {
        return rankDiscountList;
    }

    public void setRankDiscountList(List<RankDiscount> rankDiscountList) {
        this.rankDiscountList = rankDiscountList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (rankID != null ? rankID.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Rank)) {
            return false;
        }
        Rank other = (Rank) object;
        if ((this.rankID == null && other.rankID != null) || (this.rankID != null && !this.rankID.equals(other.rankID))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "model.Rank[ rankID=" + rankID + " ]";
    }
    
}
