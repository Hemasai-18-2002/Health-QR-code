package com.healthqr.healthqr_core.service;

import com.healthqr.healthqr_core.dto.PatientProfileDTO;
import com.healthqr.healthqr_core.model.EmergencyContact;
import com.healthqr.healthqr_core.model.MedicalProfile;
import com.healthqr.healthqr_core.model.User;
import com.healthqr.healthqr_core.repository.EmergencyContactRepository;
import com.healthqr.healthqr_core.repository.MedicalProfileRepository;
import com.healthqr.healthqr_core.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

//    @PostMapping
//    public User createUser(@RequestBody User user) {
//        return userRepository.save(user);
//    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);

    }

    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Autowired
    private MedicalProfileRepository medicalProfileRepository;

    @Autowired
    private EmergencyContactRepository emergencyContactRepository;

    public User saveFullProfile(PatientProfileDTO dto) {
        // Save User
        User user = dto.getUser();
        user = userRepository.save(user);

        // Save MedicalProfile
        MedicalProfile profile = dto.getMedicalProfile();
        profile.setUser(user);
        profile = medicalProfileRepository.save(profile);

        // Save EmergencyContacts
        List<EmergencyContact> contacts = dto.getEmergencyContacts();
        for (EmergencyContact contact : contacts) {
            contact.setMedicalProfile(profile);
            emergencyContactRepository.save(contact);
        }

        // Link profile to user
        user.setMedicalProfile(profile);
        return user;
    }

}
