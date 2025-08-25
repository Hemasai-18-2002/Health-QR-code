package com.healthqr.healthqr_core.controller;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.healthqr.healthqr_core.dto.PatientProfileDTO;
import com.healthqr.healthqr_core.model.User;
import com.healthqr.healthqr_core.model.MedicalProfile;
import com.healthqr.healthqr_core.model.EmergencyContact;
import com.healthqr.healthqr_core.service.UserService;
import com.healthqr.healthqr_core.service.MedicalProfileService;
import com.healthqr.healthqr_core.service.EmergencyContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayOutputStream;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private MedicalProfileService medicalProfileService;

    @Autowired
    private EmergencyContactService emergencyContactService;

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @GetMapping("/scan/{username}")
    public ResponseEntity<User> getUserByUsername(@PathVariable String username) {
        User user = userService.getUserByUsername(username);
        return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @PutMapping
    public User updateUser(@RequestBody User user) {
        return userService.saveUser(user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUserById(id);
    }

    @PostMapping("/full-profile")
    public ResponseEntity<User> createFullProfile(@RequestBody PatientProfileDTO dto) {
        User savedUser = userService.saveFullProfile(dto);
        return ResponseEntity.ok(savedUser);
    }


    @GetMapping("/{id}/generate-full-qr")
    public ResponseEntity<byte[]> generateFullQr(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user == null || user.getMedicalProfile() == null) {
            return ResponseEntity.notFound().build();
        }

        MedicalProfile profile = user.getMedicalProfile();
        List<EmergencyContact> contacts = emergencyContactService.getContactsByMedicalProfileId(profile.getId());

        StringBuilder qrContent = new StringBuilder();
        qrContent.append("Patient Profile\n")
                .append("Name: ").append(profile.getFullName()).append("\n")
                .append("DOB: ").append(profile.getDateOfBirth()).append("\n")
                .append("Gender: ").append(profile.getGender()).append("\n")
                .append("Blood Group: ").append(profile.getBloodGroup()).append("\n")
                .append("Diseases: ").append(profile.getChronicDiseases()).append("\n")
                .append("Allergies: ").append(profile.getAllergies()).append("\n")
                .append("Medications: ").append(profile.getMedications()).append("\n\n")
                .append("Emergency Contacts:\n");

        for (EmergencyContact contact : contacts) {
            qrContent.append(contact.getName()).append(" (")
                    .append(contact.getRelationship()).append("): ")
                    .append(contact.getPhoneNumber()).append("\n");
        }

        try {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            BitMatrix matrix = new MultiFormatWriter().encode(qrContent.toString(), BarcodeFormat.QR_CODE, 300, 300);
            MatrixToImageWriter.writeToStream(matrix, "PNG", stream);

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_TYPE, MediaType.IMAGE_PNG_VALUE)
                    .body(stream.toByteArray());

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

}
