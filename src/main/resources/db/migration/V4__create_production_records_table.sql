
CREATE TABLE production_records (
    id BIGSERIAL PRIMARY KEY,
    production_code VARCHAR(50) NOT NULL UNIQUE,
    product_name VARCHAR(150) NOT NULL,
    process_stage VARCHAR(100) NOT NULL,
    quantity INTEGER NOT NULL,
    status VARCHAR(30) NOT NULL,
    material_lot_code VARCHAR(50),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_production_material_lot
        FOREIGN KEY (material_lot_code)
        REFERENCES material_lots(lot_code)
);

CREATE INDEX idx_production_code
    ON production_records(production_code);

CREATE INDEX idx_production_status
    ON production_records(status);

CREATE INDEX idx_production_material_lot
    ON production_records(material_lot_code);
