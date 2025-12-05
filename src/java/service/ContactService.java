/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import dao.ContactDao;
import model.Contact;
import java.util.List;

public class ContactService {
    private ContactDao contactDAO = new ContactDao();

    public void saveContact(Contact contact) {
        contactDAO.insertContact(contact);
    }

    public List<Contact> getAllContacts() {
        return contactDAO.findAll();
    }

    public void deleteContact(int id) {
        contactDAO.deleteContact(id);
    }
}