
package com.threadtrace.threadtrace;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CertificateVerificationController {

    private final CertificateRepository certificateRepository;

    public CertificateVerificationController(CertificateRepository certificateRepository) {
        this.certificateRepository = certificateRepository;
    }

    @GetMapping("/certificates/verify")
    public String verifyCertificate(
            @RequestParam(required = false) Long certificateId,
            Model model) {

        model.addAttribute("certificateId", certificateId);

        if (certificateId != null) {
            Certificate certificate = certificateRepository
                    .findById(certificateId)
                    .orElse(null);

            model.addAttribute("certificate", certificate);

            if (certificate == null) {
                model.addAttribute("errorMessage",
                        "No certificate found with this ID.");
            }
        }

        return "certificate-verification";
    }
}
