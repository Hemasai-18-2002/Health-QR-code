package com.healthqr.healthqr_core.dto;

import com.healthqr.healthqr_core.model.MedicalProfile;
import com.healthqr.healthqr_core.model.EmergencyContact;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
public class FullMedicalInfoDTO extends BasicMedicalInfoDTO {

    private LocalDate dateOfBirth;
    private String gender;
    private List<String> chronicDiseases;
    private List<String> medications;
    private String notes;
    private String address;
    private String aadharNumber;
    private String phoneNumber;
    private List<EmergencyContact> emergencyContacts;

    public FullMedicalInfoDTO(MedicalProfile profile, List<EmergencyContact> contacts) {
        super(profile);
        this.dateOfBirth = profile.getDateOfBirth();
        this.gender = profile.getGender();
//        this.chronicDiseases = profile.getChronicDiseases();
//        this.medications = profile.getMedications();
        this.notes = profile.getNotes();
        this.address = profile.getAddress();
        this.aadharNumber = profile.getAadharNumber();
        this.phoneNumber = profile.getPhoneNumber();
        this.emergencyContacts = contacts;
    }



        // Getters and setters


    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public List<String> getChronicDiseases() {
        return chronicDiseases;
    }

    public void setChronicDiseases(List<String> chronicDiseases) {
        this.chronicDiseases = chronicDiseases;
    }

    public List<String> getMedications() {
        return medications;
    }

    public void setMedications(List<String> medications) {
        this.medications = medications;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public List<EmergencyContact> getEmergencyContacts() {
        return emergencyContacts;
    }

    public void setEmergencyContacts(List<EmergencyContact> emergencyContacts) {
        this.emergencyContacts = emergencyContacts;
    }

    public FullMedicalInfoDTO(MedicalProfile profile) {
        super(profile);


    }


}
