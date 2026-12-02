package com.example.contact_api.repository;

import com.example.contact_api.data.Contact;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;


@Repository
public class InMemoryContactRepository implements ContactRepository {

    private final Map<Long, Contact> contacts =
            new LinkedHashMap<>();

    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public List<Contact> findAll() {
        return new ArrayList<>(contacts.values());
    }

    @Override
    public Optional<Contact> findById(Long id) {
        return Optional.ofNullable(contacts.get(id));
    }

    @Override
    public Contact save(Contact contact) {

        Long id = contact.getId(); // saves the id in a variable of type Long variable

        if ( id == null ) {

            id = nextId.getAndIncrement();

        }

        Contact saved = new Contact(

                contact.getName(),
                contact.getEmail(),
                contact.getPhone(),
                id
        );

        contacts.put(id, saved);
        return saved;
    }

    @Override
    public boolean deleteById(Long id) {
        return contacts.remove(id) != null;
    }

    @Override
    public Optional<Contact> findByEmail(String email) {
        return contacts.values()
                .stream()
                .filter(contact ->
                        contact.getEmail().equalsIgnoreCase(email.trim()))
                .findFirst();
    }
}

