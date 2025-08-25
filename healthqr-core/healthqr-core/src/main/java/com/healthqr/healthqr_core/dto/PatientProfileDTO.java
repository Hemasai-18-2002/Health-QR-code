package com.healthqr.healthqr_core.dto;

import com.healthqr.healthqr_core.model.User;
import com.healthqr.healthqr_core.model.MedicalProfile;
import com.healthqr.healthqr_core.model.EmergencyContact;

import java.util.List;

public class PatientProfileDTO {
    private User user;
    private MedicalProfile medicalProfile;
    private List<EmergencyContact> emergencyContacts;

    public PatientProfileDTO() {
    }

    public PatientProfileDTO(User user, MedicalProfile medicalProfile, List<EmergencyContact> emergencyContacts) {
        this.user = user;
        this.medicalProfile = medicalProfile;
        this.emergencyContacts = emergencyContacts;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public MedicalProfile getMedicalProfile() {
        return medicalProfile;
    }

    public void setMedicalProfile(MedicalProfile medicalProfile) {
        this.medicalProfile = medicalProfile;
    }

    public List<EmergencyContact> getEmergencyContacts() {
        return emergencyContacts;
    }

    public void setEmergencyContacts(List<EmergencyContact> emergencyContacts) {
        this.emergencyContacts = emergencyContacts;
    }
}
