/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.GenericDao;
import dao.UserDao;
import java.math.BigDecimal;
import java.util.List;
import model.Rank;
import model.Roles;
import model.Users;

/**
 *
 * @author doanc
 */
public class UserService implements IUserService {

    private final GenericDao<Users> genericDao;
    private final UserDao userDao;

    public UserService() {
        this.genericDao = new GenericDao<>(Users.class);
        this.userDao = new UserDao();
    }

    @Override
    public void updateRank(Users user) {
        userDao.updateRank(user);
    }

    @Override
    public void update(Users user) {
        genericDao.update(user);
    }

    @Override
    public Users getUser(String userName, String passWord) {
        return userDao.getUser(userName, passWord);
    }

    @Override
    public String getRole(String userName, String passWord) {
        return userDao.getRole(userName, passWord);
    }

    @Override
    public void insertUser(Users user) {
        userDao.insertUser(user);
    }

    @Override
    public String generateNextUserCode() {
        String lastCode = userDao.getLastUserCode(); // ví dụ: "U003"
        if (lastCode == null) {
            return "U001";
        }

        int number = Integer.parseInt(lastCode.substring(1)); // cắt bỏ chữ U
        number++;
        return String.format("U%03d", number); // kết quả: U004
    }

    @Override
    public Users getUserByEmail(String email) {
        return userDao.getUserByEmail(email);
    }

    @Override
    public Roles getRoleByName(String name) {
        return userDao.getRoleByName(name);
    }

    @Override
    public BigDecimal findPercentageByRankID(Rank rankId) {
        return userDao.findPercentageByRankID(rankId);
    }

    @Override
    public List<Users> getAllUser() {
        return genericDao.findAll();
    }

    @Override
    public void updateUserProfile(Users user, String username, String password, String email, String phone, String address) {
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setPhone(phone);
        user.setAddress(address);
        userDao.updateUserProfile(user);
    }
@Override
    public void updateDecoration(Users user, String avatarPath, String bannerPath) {
        userDao.updateAvatarAndBanner(user, avatarPath, bannerPath);
    }
@Override
    public Users findUserById(int userId) {
        return userDao.findById(userId);
    }
@Override
    public void updateUserProfileAndAvatar(Users user, String username, String password, String email, String phone, String address, String avatarPath) {
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setPhone(phone);
        user.setAddress(address);
        user.setAvatarPath(avatarPath);
        new UserDao().updateUser(user);
    }
@Override
    public void updateBanner(Users user, String bannerPath) {
        user.setBannerPath(bannerPath);
        new UserDao().updateUser(user);
    }
    @Override
    public int countUsers(){
        return userDao.countUsers();
    }
    @Override
    public List<Object[]> getTop5Buyers(){
        return userDao.getTop5Buyers();
    }
}
