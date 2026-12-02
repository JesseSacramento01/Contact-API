package com.example.contact_api.repository;

import com.example.contact_api.data.Contact;

import java.util.List;
import java.util.Optional;

public interface ContactRepository {

        List<Contact> findAll();

        Optional<Contact> findById(Long id);

        Contact save(Contact contact);

        boolean deleteById(Long id);

        Optional<Contact> findByEmail(String email);
    }
