CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.tariff (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    approved_by VARCHAR(40),
    product_code VARCHAR(40),
    score INTEGER,
    reference VARCHAR(40),
    term INTEGER,
    customer_id VARCHAR(40),
    attempts INTEGER,
    priority INTEGER,
    currency VARCHAR(40),
    due_date DATE,
    effective_date DATE,
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    region VARCHAR(12),
    reason_code VARCHAR(40),
    status VARCHAR(12),
    expiry_date DATE
);

CREATE INDEX ix_tariff_external_id ON pricing.tariff (external_id);
CREATE INDEX ix_tariff_branch_code ON pricing.tariff (branch_code);
