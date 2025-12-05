/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package service;

import java.math.BigDecimal;
import java.util.List;
import model.Rank;
import model.Roles;
import model.Users;

/**
 *
 * @author HUNG
 */
public interface IUserService {

    Users getUser(String userName, String passWord);

    String getRole(String userName, String passWord);

    public void insertUser(Users user);

    public String generateNextUserCode();

    public Users getUserByEmail(String email);

    public Roles getRoleByName(String name);

    public void update(Users user);

    public void updateRank(Users user);

    public BigDecimal findPercentageByRankID(Rank rankId);

    public List<Users> getAllUser();

    public void updateUserProfile(Users user, String username, String password, String email, String phone, String address);

    public void updateDecoration(Users user, String avatarPath, String bannerPath);

    public Users findUserById(int userId);

    public void updateUserProfileAndAvatar(Users user, String username, String password, String email, String phone, String address, String avatarPath);

    public void updateBanner(Users user, String bannerPath);
    
    public int countUsers();
    
    public List<Object[]> getTop5Buyers();
}
