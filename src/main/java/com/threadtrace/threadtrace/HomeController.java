
package com.threadtrace.threadtrace;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class HomeController {

    private final SupplierRepository supplierRepository;
    private final CertificateRepository certificateRepository;
    private final MaterialLotRepository materialLotRepository;
    private final ProductionRecordRepository productionRepository;
    private final SustainabilityRecordRepository sustainabilityRepository;

    public HomeController(
            SupplierRepository supplierRepository,
            CertificateRepository certificateRepository,
            MaterialLotRepository materialLotRepository,
            ProductionRecordRepository productionRepository,
            SustainabilityRecordRepository sustainabilityRepository) {

        this.supplierRepository = supplierRepository;
        this.certificateRepository = certificateRepository;
        this.materialLotRepository = materialLotRepository;
        this.productionRepository = productionRepository;
        this.sustainabilityRepository = sustainabilityRepository;
    }

    @GetMapping({"/", "/dashboard"})
    public String dashboard() {
        return "dashboard";
    }

    // DIGITAL PRODUCT PASSPORT - DEFAULT
    @GetMapping("/passport")
    public String passport(Model model) {

        List<ProductionRecord> records = productionRepository.findAll();

        ProductionRecord passportRecord = records.stream()
                .findFirst()
                .orElse(null);

        loadPassportData(passportRecord, model);

        return "passport";
    }

    // DIGITAL PRODUCT PASSPORT - UNIQUE PRODUCT
    @GetMapping("/passport/{productionCode}")
    public String uniquePassport(
            @PathVariable String productionCode,
            Model model) {

        ProductionRecord passportRecord = productionRepository.findAll()
                .stream()
                .filter(record -> record.getProductionCode() != null
                        && record.getProductionCode()
                                .equalsIgnoreCase(productionCode))
                .findFirst()
                .orElse(null);

        loadPassportData(passportRecord, model);

        return "passport";
    }

    // LOAD PRODUCT, MATERIAL LOT AND SUPPLIER INFORMATION
    private void loadPassportData(
            ProductionRecord passportRecord,
            Model model) {

        model.addAttribute("passportRecord", passportRecord);

        if (passportRecord != null) {

            MaterialLot linkedLot = materialLotRepository.findAll()
                    .stream()
                    .filter(lot -> lot.getLotCode() != null
                            && lot.getLotCode().equals(
                                    passportRecord.getMaterialLotCode()))
                    .findFirst()
                    .orElse(null);

            model.addAttribute("linkedLot", linkedLot);

            if (linkedLot != null) {

                Supplier linkedSupplier = supplierRepository.findAll()
                        .stream()
                        .filter(supplier -> supplier.getName() != null
                                && supplier.getName().equalsIgnoreCase(
                                        linkedLot.getSupplierName()))
                        .findFirst()
                        .orElse(null);

                model.addAttribute("linkedSupplier", linkedSupplier);

            } else {
                model.addAttribute("linkedSupplier", null);
            }

        } else {
            model.addAttribute("linkedLot", null);
            model.addAttribute("linkedSupplier", null);
        }
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/suppliers")
    public String suppliers(Model model) {

        List<Supplier> suppliers = supplierRepository.findAll();

        long total = suppliers.size();

        long verified = suppliers.stream()
                .filter(s -> "Verified".equalsIgnoreCase(s.getStatus()))
                .count();

        long pending = suppliers.stream()
                .filter(s -> "Pending".equalsIgnoreCase(s.getStatus()))
                .count();

        model.addAttribute("suppliers", suppliers);
        model.addAttribute("totalCount", total);
        model.addAttribute("verifiedCount", verified);
        model.addAttribute("pendingCount", pending);

        return "suppliers";
    }

    @GetMapping("/production")
    public String production(Model model) {

        List<ProductionRecord> records = productionRepository.findAll();

        long total = records.size();

        long completed = records.stream()
                .filter(r -> "Completed".equalsIgnoreCase(r.getStatus()))
                .count();

        long inProgress = records.stream()
                .filter(r -> "In Progress".equalsIgnoreCase(r.getStatus()))
                .count();

        model.addAttribute("productionRecords", records);
        model.addAttribute("totalCount", total);
        model.addAttribute("completedCount", completed);
        model.addAttribute("inProgressCount", inProgress);

        model.addAttribute("materialLots", materialLotRepository.findAll());

        return "production";
    }

    @GetMapping("/material-lots")
    public String materialLots(Model model) {

        List<MaterialLot> materialLots = materialLotRepository.findAll();

        long total = materialLots.size();

        long verified = materialLots.stream()
                .filter(m -> "Verified".equalsIgnoreCase(m.getStatus()))
                .count();

        long pending = materialLots.stream()
                .filter(m -> "Pending".equalsIgnoreCase(m.getStatus()))
                .count();

        model.addAttribute("materialLots", materialLots);
        model.addAttribute("totalCount", total);
        model.addAttribute("verifiedCount", verified);
        model.addAttribute("pendingCount", pending);

        return "material-lots";
    }

    // SUSTAINABILITY OVERVIEW
    @GetMapping("/sustainability")
    public String sustainability(Model model) {

        List<MaterialLot> materialLots = materialLotRepository.findAll();
        List<ProductionRecord> productionRecords = productionRepository.findAll();

        // Load saved sustainability records
        List<SustainabilityRecord> sustainabilityRecords =
                sustainabilityRepository.findAll();

        long totalLots = materialLots.size();

        long verifiedLots = materialLots.stream()
                .filter(lot -> "Verified".equalsIgnoreCase(lot.getStatus()))
                .count();

        long pendingLots = materialLots.stream()
                .filter(lot -> "Pending".equalsIgnoreCase(lot.getStatus()))
                .count();

        double totalMaterialQuantity = materialLots.stream()
                .mapToDouble(lot -> {
                    Number quantity = lot.getQuantity();
                    return quantity == null ? 0 : quantity.doubleValue();
                })
                .sum();

        double totalProductionQuantity = productionRecords.stream()
                .mapToDouble(record -> {
                    Number quantity = record.getQuantity();
                    return quantity == null ? 0 : quantity.doubleValue();
                })
                .sum();

        double verificationProgress = totalLots == 0
                ? 0
                : (verifiedLots * 100.0) / totalLots;

        model.addAttribute("totalLots", totalLots);
        model.addAttribute("verifiedLots", verifiedLots);
        model.addAttribute("pendingLots", pendingLots);
        model.addAttribute("totalMaterialQuantity", totalMaterialQuantity);
        model.addAttribute("totalProductionQuantity", totalProductionQuantity);
        model.addAttribute("verificationProgress", verificationProgress);

        // Send saved environmental records to HTML
        model.addAttribute("sustainabilityRecords", sustainabilityRecords);

        return "sustainability";
    }

    @GetMapping("/certificates")
    public String certificates(Model model) {

        List<Certificate> certificates = certificateRepository.findAll();

        long total = certificates.size();

        long verified = certificates.stream()
                .filter(c -> "Verified".equalsIgnoreCase(c.getStatus()))
                .count();

        long pending = certificates.stream()
                .filter(c -> "Pending".equalsIgnoreCase(c.getStatus()))
                .count();

        model.addAttribute("certificates", certificates);
        model.addAttribute("totalCount", total);
        model.addAttribute("verifiedCount", verified);
        model.addAttribute("pendingCount", pending);

        return "certificates";
    }
}
