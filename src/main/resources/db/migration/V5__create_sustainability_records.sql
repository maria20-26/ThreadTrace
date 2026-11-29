CREATE TABLE sustainability_records (
    id BIGSERIAL PRIMARY KEY,
    water_usage NUMERIC(12,2) NOT NULL,
    energy_usage NUMERIC(12,2) NOT NULL,
    carbon_emission NUMERIC(12,2) NOT NULL,
    material_waste NUMERIC(12,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);