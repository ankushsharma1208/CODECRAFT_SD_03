package com.example.contactmanager.controller;

import com.example.contactmanager.model.Contact;
import com.example.contactmanager.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ContactController {

    @Autowired
    private ContactService service;

    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("contacts", service.getAllContacts());
        return "contact-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("contact", new Contact());
        return "contact-form";
    }

    @PostMapping("/save")
    public String saveContact(@ModelAttribute("contact") Contact contact) {
        if (contact.getId() == 0) {
            service.addContact(contact);
        } else {
            service.updateContact(contact);
        }
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editContact(@PathVariable int id, Model model) {
        model.addAttribute("contact", service.getContactById(id));
        return "contact-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteContact(@PathVariable int id) {
        service.deleteContact(id);
        return "redirect:/";
    }
}
