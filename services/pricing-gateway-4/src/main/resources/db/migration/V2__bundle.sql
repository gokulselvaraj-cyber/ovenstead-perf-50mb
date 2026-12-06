CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.bundle (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    risk_band VARCHAR(12),
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    note VARCHAR(40),
    region VARCHAR(12),
    external_id VARCHAR(40),
    term INTEGER,
    priority INTEGER,
    channel VARCHAR(12),
    account_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    attempts INTEGER,
    active BOOLEAN,
    effective_date DATE,
    status VARCHAR(12),
    rate_percent NUMERIC(6,3),
    score INTEGER,
    amount NUMERIC(14,2),
    due_date DATE,
    expiry_date DATE,
    customer_id VARCHAR(40),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_bundle_reference ON pricing.bundle (reference);
CREATE INDEX ix_bundle_reason_code ON pricing.bundle (reason_code);
