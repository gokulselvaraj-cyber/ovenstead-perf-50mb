CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.bundle (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    currency VARCHAR(40),
    term INTEGER,
    risk_band VARCHAR(12),
    score INTEGER,
    approved_by VARCHAR(40),
    note VARCHAR(40),
    region VARCHAR(12),
    product_code VARCHAR(40),
    attempts INTEGER,
    reference VARCHAR(40),
    priority INTEGER,
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    active BOOLEAN,
    expiry_date DATE,
    external_id VARCHAR(40)
);

CREATE INDEX ix_bundle_currency ON pricing.bundle (currency);
CREATE INDEX ix_bundle_approved_by ON pricing.bundle (approved_by);
