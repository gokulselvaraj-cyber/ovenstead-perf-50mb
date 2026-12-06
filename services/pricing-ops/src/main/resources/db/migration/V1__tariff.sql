CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.tariff (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    attempts INTEGER,
    term INTEGER,
    expiry_date DATE,
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    status VARCHAR(12),
    rate_percent NUMERIC(6,3),
    reference VARCHAR(40),
    score INTEGER,
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    external_id VARCHAR(40),
    currency VARCHAR(40),
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    region VARCHAR(12),
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    due_date DATE,
    reason_code VARCHAR(40),
    active BOOLEAN,
    amount NUMERIC(14,2),
    priority INTEGER
);

CREATE INDEX ix_tariff_product_code ON pricing.tariff (product_code);
CREATE INDEX ix_tariff_expiry_date ON pricing.tariff (expiry_date);
