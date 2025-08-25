package com.healthqr.healthqr_core.controller;

import com.healthqr.healthqr_core.model.EmergencyContact;
import com.healthqr.healthqr_core.service.EmergencyContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/emergency-contacts")
public class EmergencyContactController {

    @Autowired
    private EmergencyContactService emergencyContactService;

    @GetMapping
    public List<EmergencyContact> getAllContacts() {
        return emergencyContactService.getAllContacts();
    }

    @GetMapping("/{id}")
    public EmergencyContact getContact(@PathVariable Long id) {
        return emergencyContactService.getContactById(id);
    }

    @PostMapping
    public EmergencyContact createContact(@RequestBody EmergencyContact contact) {
        return emergencyContactService.saveContact(contact);
    }

    @PutMapping
    public EmergencyContact updateContact(@RequestBody EmergencyContact contact) {
        return emergencyContactService.saveContact(contact);
    }

    @DeleteMapping("/{id}")
    public void deleteContact(@PathVariable Long id) {
        emergencyContactService.deleteContact(id);
    }
}
