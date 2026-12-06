CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.tariff (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    attempts INTEGER,
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    reference VARCHAR(40),
    due_date DATE,
    approved_by VARCHAR(40),
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    score INTEGER,
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    status VARCHAR(12),
    priority INTEGER,
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    active BOOLEAN,
    account_id VARCHAR(40),
    note VARCHAR(40),
    expiry_date DATE,
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    term INTEGER
);

CREATE INDEX ix_tariff_branch_code ON pricing.tariff (branch_code);
CREATE INDEX ix_tariff_external_id ON pricing.tariff (external_id);
