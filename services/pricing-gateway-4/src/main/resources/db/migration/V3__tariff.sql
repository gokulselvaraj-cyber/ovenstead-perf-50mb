CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.tariff (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    approved_by VARCHAR(40),
    term INTEGER,
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    effective_date DATE,
    attempts INTEGER,
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    note VARCHAR(40),
    external_id VARCHAR(40),
    priority INTEGER,
    currency VARCHAR(40),
    customer_id VARCHAR(40),
    score INTEGER,
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    channel VARCHAR(12),
    active BOOLEAN,
    status VARCHAR(12),
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    branch_code VARCHAR(40),
    due_date DATE
);

CREATE INDEX ix_tariff_reference ON pricing.tariff (reference);
CREATE INDEX ix_tariff_approved_by ON pricing.tariff (approved_by);
