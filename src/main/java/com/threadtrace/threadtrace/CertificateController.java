
package com.threadtrace.threadtrace;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.UUID;

@Controller
public class CertificateController {

    private final CertificateRepository certificateRepository;

    private static final Path UPLOAD_DIR =
            Paths.get("uploads", "certificates").toAbsolutePath().normalize();

    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024;

    public CertificateController(CertificateRepository certificateRepository) {
        this.certificateRepository = certificateRepository;
    }

    @PostMapping("/certificates/add")
    public String addCertificate(
            @RequestParam String certificateName,
            @RequestParam String supplierName,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate issueDate,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate expiryDate,
            @RequestParam String status,
            @RequestParam(value = "evidenceFile", required = false)
            MultipartFile evidenceFile,
            RedirectAttributes redirectAttributes) {

        if (certificateName.isBlank()
                || supplierName.isBlank()
                || status.isBlank()) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Please fill in all required fields."
            );
            return "redirect:/certificates";
        }

        Certificate certificate = new Certificate();

        certificate.setCertificateName(certificateName.trim());
        certificate.setSupplierName(supplierName.trim());
        certificate.setIssueDate(issueDate);
        certificate.setExpiryDate(expiryDate);
        certificate.setStatus(status.trim());

        if (evidenceFile != null && !evidenceFile.isEmpty()) {

            if (evidenceFile.getSize() > MAX_FILE_SIZE) {
                redirectAttributes.addFlashAttribute(
                        "errorMessage",
                        "File size must not exceed 10 MB."
                );
                return "redirect:/certificates";
            }

            String originalName = evidenceFile.getOriginalFilename();

            if (originalName == null || originalName.isBlank()) {
                redirectAttributes.addFlashAttribute(
                        "errorMessage",
                        "Invalid file name."
                );
                return "redirect:/certificates";
            }

            String extension = "";
            int dotIndex = originalName.lastIndexOf('.');

            if (dotIndex >= 0) {
                extension = originalName.substring(dotIndex).toLowerCase();
            }

            if (!extension.equals(".pdf")
                    && !extension.equals(".jpg")
                    && !extension.equals(".jpeg")
                    && !extension.equals(".png")) {

                redirectAttributes.addFlashAttribute(
                        "errorMessage",
                        "Only PDF, JPG, JPEG and PNG files are allowed."
                );
                return "redirect:/certificates";
            }

            String storedFileName = UUID.randomUUID() + extension;

            try {
                Files.createDirectories(UPLOAD_DIR);

                Path destination = UPLOAD_DIR.resolve(storedFileName).normalize();

                if (!destination.startsWith(UPLOAD_DIR)) {
                    throw new IOException("Invalid upload path.");
                }

                evidenceFile.transferTo(destination);

                certificate.setEvidenceFileName(storedFileName);

            } catch (IOException e) {
                redirectAttributes.addFlashAttribute(
                        "errorMessage",
                        "Evidence upload failed. Please try again."
                );
                return "redirect:/certificates";
            }
        }

        certificateRepository.save(certificate);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Certificate added successfully!"
        );

        return "redirect:/certificates";
    }

    // Open uploaded certificate evidence
    @GetMapping("/certificates/evidence/{fileName}")
    public ResponseEntity<Resource> viewEvidence(
            @PathVariable String fileName) {

        try {
            if (!fileName.matches(
                    "^[a-fA-F0-9-]{36}\\.(pdf|jpg|jpeg|png)$")) {
                return ResponseEntity.notFound().build();
            }

            Path filePath = UPLOAD_DIR.resolve(fileName).normalize();

            if (!filePath.startsWith(UPLOAD_DIR)
                    || !Files.exists(filePath)
                    || !Files.isRegularFile(filePath)) {
                return ResponseEntity.notFound().build();
            }

            String contentType = Files.probeContentType(filePath);

            if (contentType == null) {
                contentType = "application/octet-stream";
            }

            Resource resource =
                    new ByteArrayResource(Files.readAllBytes(filePath));

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .header(
                            HttpHeaders.CONTENT_DISPOSITION,
                            "inline; filename=\"" + fileName + "\""
                    )
                    .body(resource);

        } catch (IOException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
