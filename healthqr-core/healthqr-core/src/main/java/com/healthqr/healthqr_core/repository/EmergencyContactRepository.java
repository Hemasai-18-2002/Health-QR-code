package com.healthqr.healthqr_core.repository;

import com.healthqr.healthqr_core.model.EmergencyContact;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmergencyContactRepository extends JpaRepository<EmergencyContact, Long> {

    List<EmergencyContact> findByMedicalProfileId(Long medicalProfileId);
    List<EmergencyContact> findByMedicalProfileIdAndIsPrimaryTrue(Long medicalProfileId);

}
