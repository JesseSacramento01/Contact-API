package com.example.contact_api.dto;


public class ContactResponse {

    private final Long id;
    private final String name;
    private final String email;
    private final String phone;

    public ContactResponse(Long id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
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

