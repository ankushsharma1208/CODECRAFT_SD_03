package com.example.contactmanager.service;

import com.example.contactmanager.model.Contact;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ContactService {
    private final Map<Integer, Contact> contacts = new LinkedHashMap<>();
    private int currentId = 1;

    public List<Contact> getAllContacts() {
        return new ArrayList<>(contacts.values());
    }

    public void addContact(Contact contact) {
        contact.setId(currentId++);
        contacts.put(contact.getId(), contact);
    }

    public Contact getContactById(int id) {
        return contacts.get(id);
    }

    public void updateContact(Contact contact) {
        contacts.put(contact.getId(), contact);
    }

    public void deleteContact(int id) {
        contacts.remove(id);
    }
}
