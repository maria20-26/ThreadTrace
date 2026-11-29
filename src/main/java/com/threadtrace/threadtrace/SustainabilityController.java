
package com.threadtrace.threadtrace;

import java.math.BigDecimal;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class SustainabilityController {

    private final SustainabilityRecordRepository repository;

    public SustainabilityController(SustainabilityRecordRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/sustainability/add")
    public String addRecord(
            @RequestParam BigDecimal waterUsage,
            @RequestParam BigDecimal energyUsage,
            @RequestParam BigDecimal carbonEmission,
            @RequestParam BigDecimal materialWaste,
            RedirectAttributes redirectAttributes) {

        if (waterUsage.signum() < 0 ||
            energyUsage.signum() < 0 ||
            carbonEmission.signum() < 0 ||
            materialWaste.signum() < 0) {

            redirectAttributes.addFlashAttribute(
                "errorMessage", "Values cannot be negative."
            );
            return "redirect:/sustainability";
        }

        SustainabilityRecord record = new SustainabilityRecord();
        record.setWaterUsage(waterUsage);
        record.setEnergyUsage(energyUsage);
        record.setCarbonEmission(carbonEmission);
        record.setMaterialWaste(materialWaste);

        repository.save(record);

        redirectAttributes.addFlashAttribute(
            "successMessage", "Sustainability record added successfully!"
        );

        return "redirect:/sustainability";
    }
}
