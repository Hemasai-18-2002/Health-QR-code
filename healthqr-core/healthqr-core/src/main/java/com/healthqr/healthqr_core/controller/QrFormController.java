package com.healthqr.healthqr_core.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class QrFormController {

    @GetMapping("/qr-form")
    public String showQrForm() {
        return "qr-form";
    }
}
