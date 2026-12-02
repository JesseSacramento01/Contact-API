package com.example.contact_api.data;

import java.util.Objects;

public class Contact {

    private Long id;
    private String name;
    private String email;
    private String phone;

    public Contact(String name, String email, String phone, Long id) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name can't be null or empty");
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("email can't be null or empty");
        }

        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public Contact(String name, String email, String phone) {

        this(name, email, phone, null);

    }




    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Contact contact = (Contact) o;
        return Objects.equals(email, contact.email);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(email);
    }
}
