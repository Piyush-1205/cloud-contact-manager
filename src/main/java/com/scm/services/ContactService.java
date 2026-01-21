package com.scm.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.scm.entities.Contact;
import com.scm.entities.User;

public interface ContactService {

    // save contact 
    Contact save(Contact contact);

    // update contact
    Contact update(Contact contact);

    // delete contact
    void delete(String id);

    // get contact by id
    Contact getById(String id);

    // get all contacts
    List<Contact> getAll();

    // search contacts
    Page<Contact> searchByName(String nameKeyword,  int size, int page, String sortBy, String order, User user);

    Page<Contact> searchByEmail(String emailKeyword, int size, int page, String sortBy, String order, User user);

    Page<Contact> searchByPhoneNumber(String phoneNumberKeyword, int size, int page, String sortBy, String order, User user);

    // get contact by user id
    List<Contact> getByUserId(String userId);

    Page<Contact> getByUser(User user, int page, int size, String sortField, String sortDirection);

}
