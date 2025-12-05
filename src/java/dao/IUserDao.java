/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package dao;

import java.math.BigDecimal;
import java.util.List;
import model.Rank;
import model.Roles;
import model.Users;

/**
 *
 * @author HUNG
 */
public interface IUserDao {

    public Users getUser(String userName, String passWord);

    public String getRole(String userName, String passWord);

    public void insertUser(Users user);

    public String getLastUserCode();

    public Users getUserByEmail(String email);

    public Roles getRoleByName(String name);

    public void updateRank(Users user);

    public BigDecimal findPercentageByRankID(Rank rankId);

    public void updateUserProfile(Users user);

    public void updateAvatarAndBanner(Users user, String avatarPath, String bannerPath);

    public void updateUser(Users user);

    public Users findById(int userId);

    public int countUsers();
    
    public List<Object[]> getTop5Buyers();

}
