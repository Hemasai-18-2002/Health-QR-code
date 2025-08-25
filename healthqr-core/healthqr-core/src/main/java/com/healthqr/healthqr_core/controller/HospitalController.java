package com.healthqr.healthqr_core.controller;

import com.healthqr.healthqr_core.service.HospitalLocatorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hospitals")
public class HospitalController {

    @Autowired
    private HospitalLocatorService hospitalLocatorService;

    @GetMapping("/nearby")
    public ResponseEntity<String> getNearbyHospitals(
            @RequestParam double lat,
            @RequestParam double lon
    ) {
        String hospitalsJson = hospitalLocatorService.getNearbyHospitals(lat, lon);
        return ResponseEntity.ok(hospitalsJson);
    }
}

