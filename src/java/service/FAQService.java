/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.FAQDao;
import java.util.List;
import model.Faq;

/**
 *
 * @author Admin
 */


public class FAQService {
    private final FAQDao faqDao = new FAQDao();

    public List<Faq> getAllFaqs() {
        return faqDao.findAll();
    }
}