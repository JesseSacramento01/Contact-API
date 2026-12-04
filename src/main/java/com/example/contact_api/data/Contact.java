package com.example.contact_api.data;

import jakarta.persistence.*;

import java.util.Locale;
import java.util.Objects;

@Entity
@Table(name = "contacts")
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false, unique = true, length = 254)
    private String email;

    @Column(length = 30)
    private String phone;

    // Required by JPA
    protected Contact() {
    }

    public Contact(String name, String email, String phone, Long id) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name can't be null or empty");
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("email can't be null or empty");
        }

        this.id = id;
        this.name = name.trim();
        this.email = email.trim().toLowerCase(Locale.ROOT);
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
}
