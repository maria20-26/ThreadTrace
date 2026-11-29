
package com.threadtrace.threadtrace;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.UUID;

@Controller
public class MaterialLotController {

    private final MaterialLotRepository materialLotRepository;

    public MaterialLotController(
            MaterialLotRepository materialLotRepository) {
        this.materialLotRepository = materialLotRepository;
    }

    @PostMapping("/material-lots/add")
    public String addMaterialLot(
            @RequestParam String materialName,
            @RequestParam String supplierName,
            @RequestParam BigDecimal quantity,
            @RequestParam String unit,
            @RequestParam String status,
            RedirectAttributes redirectAttributes) {

        if (materialName.isBlank()
                || supplierName.isBlank()
                || quantity.compareTo(BigDecimal.ZERO) <= 0
                || unit.isBlank()
                || status.isBlank()) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "Please enter valid information in all required fields."
            );

            return "redirect:/material-lots";
        }

        MaterialLot materialLot = new MaterialLot();

        String lotCode = "LOT-" +
                UUID.randomUUID().toString()
                        .substring(0, 8).toUpperCase();

        materialLot.setLotCode(lotCode);
        materialLot.setMaterialName(materialName.trim());
        materialLot.setSupplierName(supplierName.trim());
        materialLot.setQuantity(quantity);
        materialLot.setUnit(unit.trim());
        materialLot.setStatus(status.trim());

        materialLotRepository.save(materialLot);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Material lot added successfully!"
        );

        return "redirect:/material-lots";
    }
}
