
package com.threadtrace.threadtrace;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "sustainability_records")
public class SustainabilityRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "water_usage", nullable = false)
    private BigDecimal waterUsage;

    @Column(name = "energy_usage", nullable = false)
    private BigDecimal energyUsage;

    @Column(name = "carbon_emission", nullable = false)
    private BigDecimal carbonEmission;

    @Column(name = "material_waste", nullable = false)
    private BigDecimal materialWaste;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public SustainabilityRecord() {
    }

    @PrePersist
    public void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }

    public Long getId() {
        return id;
    }

    public BigDecimal getWaterUsage() {
        return waterUsage;
    }

    public void setWaterUsage(BigDecimal waterUsage) {
        this.waterUsage = waterUsage;
    }

    public BigDecimal getEnergyUsage() {
        return energyUsage;
    }

    public void setEnergyUsage(BigDecimal energyUsage) {
        this.energyUsage = energyUsage;
    }

    public BigDecimal getCarbonEmission() {
        return carbonEmission;
    }

    public void setCarbonEmission(BigDecimal carbonEmission) {
        this.carbonEmission = carbonEmission;
    }

    public BigDecimal getMaterialWaste() {
        return materialWaste;
    }

    public void setMaterialWaste(BigDecimal materialWaste) {
        this.materialWaste = materialWaste;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
