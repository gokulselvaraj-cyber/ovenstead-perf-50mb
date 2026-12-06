CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.tariff (
    id VARCHAR(36) PRIMARY KEY,
    due_date DATE,
    approved_by VARCHAR(40),
    note VARCHAR(40),
    status VARCHAR(12),
    branch_code VARCHAR(40),
    priority INTEGER,
    reason_code VARCHAR(40),
    term INTEGER,
    external_id VARCHAR(40),
    attempts INTEGER,
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    channel VARCHAR(12),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    region VARCHAR(12),
    score INTEGER,
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    product_code VARCHAR(40),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_tariff_due_date ON pricing.tariff (due_date);
CREATE INDEX ix_tariff_approved_by ON pricing.tariff (approved_by);
