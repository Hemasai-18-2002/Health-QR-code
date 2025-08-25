package com.healthqr.healthqr_core.dto;

import com.healthqr.healthqr_core.model.MedicalProfile;
import java.util.List;

public class BasicMedicalInfoDTO {
    private String fullName;
    private String bloodGroup;
    private List<String> allergies;

    public BasicMedicalInfoDTO(MedicalProfile profile) {
        this.fullName = profile.getFullName();
        this.bloodGroup = profile.getBloodGroup();
//        this.allergies = profile.getAllergies();
    }

    // Getters and setters


    public String getFullName() {
        return fullName;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public List<String> getAllergies() {
        return allergies;
    }

    public BasicMedicalInfoDTO() {


    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public void setAllergies(List<String> allergies) {
        this.allergies = allergies;
    }
}
