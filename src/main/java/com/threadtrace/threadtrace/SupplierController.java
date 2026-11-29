
package com.threadtrace.threadtrace;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.UUID;

@Controller
public class SupplierController {

    private final SupplierRepository supplierRepository;

    public SupplierController(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    @PostMapping("/suppliers/add")
    public String addSupplier(
            @RequestParam String name,
            @RequestParam String country,
            @RequestParam String material,
            @RequestParam String status,
            RedirectAttributes redirectAttributes) {

        if (name.isBlank() || country.isBlank()
                || material.isBlank() || status.isBlank()) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage", "Please fill in all supplier fields.");

            return "redirect:/suppliers";
        }

        Supplier supplier = new Supplier();

        String supplierCode = "SUP-" +
                UUID.randomUUID().toString()
                        .substring(0, 8).toUpperCase();

        supplier.setSupplierCode(supplierCode);
        supplier.setName(name.trim());
        supplier.setCountry(country.trim());
        supplier.setMaterial(material.trim());
        supplier.setStatus(status.trim());

        supplierRepository.save(supplier);

        redirectAttributes.addFlashAttribute(
                "successMessage", "Supplier saved successfully!");

        return "redirect:/suppliers";
    }
}
