package com.mgk.contact_book.repository;

import com.mgk.contact_book.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {

}
