package edu.jhcp.springboot.commerce.controller;

import edu.jhcp.springboot.commerce.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ContactController {

    private ContactService contactService;

    @Autowired
    public void setContactService(ContactService contactService){
        this.contactService = contactService;

    }

    @GetMapping("/api/contact")
    public Map<String, String> contact(){
        return contactService.getContact();
    }
}
