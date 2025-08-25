package com.healthqr.healthqr_core.service;

import com.healthqr.healthqr_core.model.EmergencyContact;
import com.healthqr.healthqr_core.repository.EmergencyContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmergencyContactService {

    @Autowired
    private EmergencyContactRepository emergencyContactRepository;

    public List<EmergencyContact> getAllContacts() {
        return emergencyContactRepository.findAll();
    }

    public EmergencyContact getContactById(Long id) {
        return emergencyContactRepository.findById(id).orElse(null);
    }

    public EmergencyContact saveContact(EmergencyContact contact) {
        return emergencyContactRepository.save(contact);
    }

    public void deleteContact(Long id) {
        emergencyContactRepository.deleteById(id);
    }

    public List<EmergencyContact> getContactsByMedicalProfileId(Long profileId) {
        return emergencyContactRepository.findByMedicalProfileId(profileId);
    }
}
