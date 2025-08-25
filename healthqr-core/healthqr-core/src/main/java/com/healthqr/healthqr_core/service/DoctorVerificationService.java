
package com.healthqr.healthqr_core.service;

//import com.healthqr.healthqr_core.model.DoctorDetails;
import org.json.JSONObject;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.util.Map;@Service
public class DoctorVerificationService {

    public static boolean verifyDoctor(String regNumber, String councilName, String regYear) {
        // Log inputs for debugging
        System.out.println("Verifying doctor with:");
        System.out.println("RegNumber: " + regNumber);
        System.out.println("CouncilName: " + councilName);
        System.out.println("RegYear: " + regYear);

        return regNumber != null && regNumber.startsWith("KA")
                && councilName != null && councilName.equalsIgnoreCase("Karnataka Medical Council")
                && regYear != null && regYear.matches("\\d{4}");
    }
}
