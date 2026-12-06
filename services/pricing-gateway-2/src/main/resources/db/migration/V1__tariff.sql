CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.tariff (
    id VARCHAR(36) PRIMARY KEY,
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    channel VARCHAR(12),
    external_id VARCHAR(40),
    attempts INTEGER,
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    reference VARCHAR(40),
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    term INTEGER,
    active BOOLEAN,
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    score INTEGER,
    approved_by VARCHAR(40),
    expiry_date DATE,
    amount NUMERIC(14,2),
    due_date DATE,
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    note VARCHAR(40),
    status VARCHAR(12),
    effective_date DATE
);

CREATE INDEX ix_tariff_product_code ON pricing.tariff (product_code);
CREATE INDEX ix_tariff_external_id ON pricing.tariff (external_id);
