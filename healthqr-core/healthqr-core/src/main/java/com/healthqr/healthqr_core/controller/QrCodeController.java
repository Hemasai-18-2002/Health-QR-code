package com.healthqr.healthqr_core.controller;

import com.healthqr.healthqr_core.model.QRCode;
import com.healthqr.healthqr_core.service.QRCodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/qrcodes")
public class QrCodeController {


    @Autowired
    private QRCodeService qrCodeService;

    @GetMapping
    public List<QRCode> getAllQRCodes() {
        return qrCodeService.getAllQRCodes();
    }

    @GetMapping("/{id}")
    public QRCode getQRCode(@PathVariable Long id) {
        return qrCodeService.getQRCodeById(id);
    }

    @PostMapping
    public QRCode createQRCode(@RequestBody QRCode qrCode) {
        return qrCodeService.saveQRCode(qrCode);
    }

    @PutMapping
    public QRCode updateQRCode(@RequestBody QRCode qrCode) {
        return qrCodeService.saveQRCode(qrCode);
    }

    @DeleteMapping("/{id}")
    public void deleteQRCode(@PathVariable Long id) {
        qrCodeService.deleteQRCode(id);
    }


}
