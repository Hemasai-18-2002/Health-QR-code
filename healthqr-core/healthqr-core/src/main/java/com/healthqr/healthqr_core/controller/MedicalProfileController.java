package com.healthqr.healthqr_core.controller;

import com.healthqr.healthqr_core.model.MedicalProfile;
import com.healthqr.healthqr_core.service.MedicalProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medical-profiles")
public class MedicalProfileController {

    @Autowired
    private MedicalProfileService medicalProfileService;

    @GetMapping
    public List<MedicalProfile> getAllProfiles() {
        return medicalProfileService.getAllProfiles();
    }

    @GetMapping("/{id}")
    public MedicalProfile getProfile(@PathVariable Long id) {
        return medicalProfileService.getProfileById(id);
    }

    @PostMapping
    public MedicalProfile createProfile(@RequestBody MedicalProfile profile) {
        return medicalProfileService.saveProfile(profile);
    }

    @PutMapping
    public MedicalProfile updateProfile(@RequestBody MedicalProfile profile) {
        return medicalProfileService.saveProfile(profile);
    }

    @DeleteMapping("/{id}")
    public void deleteProfile(@PathVariable Long id) {
        medicalProfileService.deleteProfile(id);
    }
}
