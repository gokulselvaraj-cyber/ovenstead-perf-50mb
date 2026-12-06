CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.tariff (
    id VARCHAR(36) PRIMARY KEY,
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    expiry_date DATE,
    effective_date DATE,
    branch_code VARCHAR(40),
    score INTEGER,
    risk_band VARCHAR(12),
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    status VARCHAR(12),
    due_date DATE,
    priority INTEGER,
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    reference VARCHAR(40),
    channel VARCHAR(12),
    active BOOLEAN,
    reason_code VARCHAR(40),
    term INTEGER,
    approved_by VARCHAR(40),
    region VARCHAR(12)
);

CREATE INDEX ix_tariff_external_id ON pricing.tariff (external_id);
CREATE INDEX ix_tariff_expiry_date ON pricing.tariff (expiry_date);
