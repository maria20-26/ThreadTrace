
CREATE TABLE certificates (
    id BIGSERIAL PRIMARY KEY,
    certificate_name VARCHAR(150) NOT NULL,
    supplier_name VARCHAR(150) NOT NULL,
    issue_date DATE,
    expiry_date DATE,
    status VARCHAR(30) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_certificates_supplier
ON certificates(supplier_name);

CREATE INDEX idx_certificates_status
ON certificates(status);
