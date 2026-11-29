
CREATE TABLE material_lots (
    id BIGSERIAL PRIMARY KEY,
    lot_code VARCHAR(50) NOT NULL UNIQUE,
    material_name VARCHAR(150) NOT NULL,
    supplier_name VARCHAR(150) NOT NULL,
    quantity DECIMAL(12, 2) NOT NULL,
    unit VARCHAR(30) NOT NULL,
    status VARCHAR(30) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_material_lots_code
ON material_lots(lot_code);

CREATE INDEX idx_material_lots_supplier
ON material_lots(supplier_name);

CREATE INDEX idx_material_lots_status
ON material_lots(status);
