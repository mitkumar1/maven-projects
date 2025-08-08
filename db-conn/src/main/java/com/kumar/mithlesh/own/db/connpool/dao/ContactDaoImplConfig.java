package com.kumar.mithlesh.own.db.connpool.dao;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class ContactDaoImplConfig {
    @Bean
    public ContactDaoImpl contactDaoImpl(JdbcTemplate jdbcTemplate) {
        ContactDaoImpl dao = new ContactDaoImpl();
        dao.setJdbcTemplate(jdbcTemplate);
        dao.setSqlGetAllContact("SELECT * FROM contact");
        dao.setSqlFindContactById("SELECT * FROM contact WHERE contact_id = ?");
        dao.setSqlAddContact("INSERT INTO contact (contact_id, name, email, address, phone) VALUES (:contactId, :name, :email, :address, :telephone)");
        dao.setSqlUpdateContact("UPDATE contact SET name = :name, email = :email, address = :address, phone = :telephone WHERE contact_id = :contactId");
        dao.setSqlDeleteContact("DELETE FROM contact WHERE contact_id = ?");
        return dao;
    }
}
