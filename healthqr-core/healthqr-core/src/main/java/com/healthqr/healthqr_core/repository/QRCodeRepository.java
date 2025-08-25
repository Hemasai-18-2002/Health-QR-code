package com.healthqr.healthqr_core.repository;

import com.healthqr.healthqr_core.model.QRCode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QRCodeRepository extends JpaRepository<QRCode, Long> {

    List<QRCode> findByMedicalProfileIdAndIsActiveTrue(Long medicalProfileId);

}
