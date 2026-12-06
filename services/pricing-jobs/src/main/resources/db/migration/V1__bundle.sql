CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.bundle (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    priority INTEGER,
    term INTEGER,
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    active BOOLEAN,
    currency VARCHAR(40),
    score INTEGER,
    rate_percent NUMERIC(6,3),
    attempts INTEGER,
    product_code VARCHAR(40),
    status VARCHAR(12),
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    effective_date DATE,
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    expiry_date DATE,
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    due_date DATE,
    note VARCHAR(40),
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    region VARCHAR(12)
);

CREATE INDEX ix_bundle_reference ON pricing.bundle (reference);
CREATE INDEX ix_bundle_currency ON pricing.bundle (currency);
