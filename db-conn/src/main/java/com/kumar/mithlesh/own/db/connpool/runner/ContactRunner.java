package com.kumar.mithlesh.own.db.connpool.runner;

import com.kumar.mithlesh.own.db.connpool.dao.ContactDaoImpl;
import com.kumar.mithlesh.own.db.connpool.model.Contact;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ContactRunner implements CommandLineRunner {
    private final ContactDaoImpl contactDao;

    public ContactRunner(ContactDaoImpl contactDao) {
        this.contactDao = contactDao;
    }

    @Override
    public void run(String... args) {
        List<Contact> allContacts = contactDao.getAllContacts();
        System.out.println("------------All Contacts-------------- ");
        allContacts.forEach(System.out::println);
    }
}
