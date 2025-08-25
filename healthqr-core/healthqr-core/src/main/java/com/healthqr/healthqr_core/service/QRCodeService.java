package com.healthqr.healthqr_core.service;

import com.healthqr.healthqr_core.model.QRCode;
import com.healthqr.healthqr_core.repository.QRCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QRCodeService {

    @Autowired
    private QRCodeRepository qrCodeRepository;

    public List<QRCode> getAllQRCodes() {
        return qrCodeRepository.findAll();
    }

    public QRCode getQRCodeById(Long id) {
        return qrCodeRepository.findById(id).orElse(null);
    }

    public QRCode saveQRCode(QRCode qrCode) {
        return qrCodeRepository.save(qrCode);
    }

    public void deleteQRCode(Long id) {
        qrCodeRepository.deleteById(id);
    }
}
