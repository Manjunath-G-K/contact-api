package com.mgk.contact_book.controller;
import com.mgk.contact_book.entity.Contact;
import com.mgk.contact_book.repository.ContactRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/contacts")
public class ContactController {

    private final ContactRepository repository;

    public ContactController(ContactRepository repository) {
        this.repository = repository;
    }
    //list all
    @GetMapping
    public List<Contact> getAllContacts() {
        return repository.findAll();
    }
    @PostMapping
    public Contact createContact(@RequestBody Contact contact) {
        return repository.save(contact);
    }
    //Update
    @PutMapping("/{id}")
    public Contact updateContact(@PathVariable Long id, @RequestBody Contact contactDetails) {
        Contact contact = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contact not found: " + id));
        contact.setName(contactDetails.getName());
        contact.setEmail(contactDetails.getEmail());
        contact.setPhone(contactDetails.getPhone());
        return repository.save(contact);
    }
    //delete by id
    @DeleteMapping("/{id}")
    public void deleteContact(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
