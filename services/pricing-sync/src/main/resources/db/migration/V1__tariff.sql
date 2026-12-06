CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.tariff (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    expiry_date DATE,
    region VARCHAR(12),
    approved_by VARCHAR(40),
    rate_percent NUMERIC(6,3),
    term INTEGER,
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    reason_code VARCHAR(40),
    status VARCHAR(12),
    currency VARCHAR(40),
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    note VARCHAR(40),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    score INTEGER,
    effective_date DATE,
    due_date DATE,
    external_id VARCHAR(40),
    reference VARCHAR(40),
    attempts INTEGER,
    priority INTEGER,
    product_code VARCHAR(40),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_tariff_account_id ON pricing.tariff (account_id);
CREATE INDEX ix_tariff_expiry_date ON pricing.tariff (expiry_date);
