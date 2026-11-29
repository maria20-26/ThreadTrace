
package com.threadtrace.threadtrace;

import java.util.UUID;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ProductionRecordController {

    private final ProductionRecordRepository productionRepository;
    private final MaterialLotRepository materialLotRepository;

    public ProductionRecordController(
            ProductionRecordRepository productionRepository,
            MaterialLotRepository materialLotRepository) {
        this.productionRepository = productionRepository;
        this.materialLotRepository = materialLotRepository;
    }

    @PostMapping("/production/add")
    public String addProduction(
            @RequestParam String productName,
            @RequestParam String processStage,
            @RequestParam Integer quantity,
            @RequestParam String status,
            @RequestParam(required = false) String materialLotCode,
            RedirectAttributes redirectAttributes) {

        if (productName.isBlank() || processStage.isBlank()
                || quantity == null || quantity <= 0 || status.isBlank()) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Please enter valid production information.");
            return "redirect:/production";
        }

        if (materialLotCode != null && !materialLotCode.isBlank()
                && !materialLotRepository.existsByLotCode(materialLotCode)) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Selected Material Lot does not exist.");
            return "redirect:/production";
        }

        ProductionRecord record = new ProductionRecord();
        record.setProductionCode("PROD-" +
                UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        record.setProductName(productName.trim());
        record.setProcessStage(processStage);
        record.setQuantity(quantity);
        record.setStatus(status);
        record.setMaterialLotCode(
                materialLotCode == null || materialLotCode.isBlank()
                        ? null : materialLotCode);

        productionRepository.save(record);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Production record saved successfully!");

        return "redirect:/production";
    }

    // Update the Material Lot of an existing Production Record
    @PostMapping("/production/update")
    public String updateProduction(
            @RequestParam Long id,
            @RequestParam(required = false) String materialLotCode,
            RedirectAttributes redirectAttributes) {

        ProductionRecord record = productionRepository.findById(id).orElse(null);

        if (record == null) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage", "Production record not found.");
            return "redirect:/production";
        }

        if (materialLotCode != null && !materialLotCode.isBlank()
                && !materialLotRepository.existsByLotCode(materialLotCode)) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage", "Selected Material Lot does not exist.");
            return "redirect:/production";
        }

        record.setMaterialLotCode(
                materialLotCode == null || materialLotCode.isBlank()
                        ? null : materialLotCode);

        productionRepository.save(record);

        redirectAttributes.addFlashAttribute(
                "successMessage", "Production Material Lot updated successfully!");

        return "redirect:/production";
    }
}
