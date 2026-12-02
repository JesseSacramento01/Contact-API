package com.example.contact_api.service;


import com.example.contact_api.data.Contact;
import com.example.contact_api.dto.ContactRequest;
import com.example.contact_api.dto.ContactResponse;
import com.example.contact_api.repository.ContactRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ContactService {

    private final ContactRepository repository;

    public ContactService(ContactRepository repository) {
        this.repository = repository;
    }

    public List<ContactResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ContactResponse findById(Long id) {
        Contact contact = repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Contact not found: " + id
                        )
                );

        return toResponse(contact);
    }

    public ContactResponse create(ContactRequest request) {

        validateEmailIsUnique(request);

        Contact contact = new Contact(
                request.getName(),
                request.getEmail(),
                request.getPhone()
        );

        return toResponse(repository.save(contact));
    }

    public ContactResponse update(
            Long id, ContactRequest request) {

        if (repository.findById(id).isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Contact not found: " + id
            );
        }

        validateEmailIsUnique(request); // will validate if the email is not duplicated


        Contact updated = new Contact(
                request.getName(),
                request.getEmail(),
                request.getPhone(),
                id
        );

        return toResponse(repository.save(updated));
    }

    public void delete(Long id) {
        if (!repository.deleteById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Contact not found: " + id
            );
        }
    }

    private ContactResponse toResponse(Contact contact) {
        return new ContactResponse(
                contact.getId(),
                contact.getName(),
                contact.getEmail(),
                contact.getPhone()
        );
    }

    public void validateEmailIsUnique(ContactRequest request){

        if ( repository.findByEmail(request.getEmail()).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A contact with this email already exists"
            );
        }
    }
}
