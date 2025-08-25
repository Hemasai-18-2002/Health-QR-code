package com.healthqr.healthqr_core.service;

import com.healthqr.healthqr_core.model.MedicalProfile;
import com.healthqr.healthqr_core.repository.MedicalProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicalProfileService {

    @Autowired
    private MedicalProfileRepository medicalProfileRepository;

    public List<MedicalProfile> getAllProfiles() {
        return medicalProfileRepository.findAll();
    }

    public MedicalProfile getProfileById(Long id) {
        return medicalProfileRepository.findById(id).orElse(null);
    }

    public MedicalProfile saveProfile(MedicalProfile profile) {
        return medicalProfileRepository.save(profile);
    }

    public void deleteProfile(Long id) {
        medicalProfileRepository.deleteById(id);
    }
}
