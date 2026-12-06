CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.tariff (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    priority INTEGER,
    due_date DATE,
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    effective_date DATE,
    reason_code VARCHAR(40),
    score INTEGER,
    risk_band VARCHAR(12),
    status VARCHAR(12),
    attempts INTEGER,
    region VARCHAR(12),
    note VARCHAR(40),
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    product_code VARCHAR(40),
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    expiry_date DATE,
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    channel VARCHAR(12),
    term INTEGER,
    active BOOLEAN
);

CREATE INDEX ix_tariff_reference ON pricing.tariff (reference);
CREATE INDEX ix_tariff_due_date ON pricing.tariff (due_date);
