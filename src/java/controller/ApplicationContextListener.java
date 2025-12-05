package controller;

import dao.baseDao;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener  // 🔥 Quan trọng, nếu không có sẽ không hoạt động
public class ApplicationContextListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        // Không cần code gì nếu bạn không cần xử lý khi start
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        baseDao.closeFactory();  // 🔥 Đây là phương thức đóng EntityManagerFactory
    }
}