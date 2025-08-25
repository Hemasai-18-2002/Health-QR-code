package com.healthqr.healthqr_core.service;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class HospitalLocatorService {

    public String getNearbyHospitals(double lat, double lon) {
        String url = String.format(
                "https://overpass-api.de/api/interpreter?data=[out:json];node(around:15000,%f,%f)[amenity=hospital];out;",
                lat, lon
        );

        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.set("User-Agent", "HealthQRApp/1.0 (sangati@example.com)");

        HttpEntity<String> entity = new HttpEntity<>(headers);

        try {
            ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
            return response.getBody();
        } catch (Exception e) {
            e.printStackTrace();
            return "{\"error\": \"Failed to fetch hospital data\"}";
        }
    }
}

