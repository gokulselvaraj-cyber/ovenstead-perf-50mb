CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.bundle (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    expiry_date DATE,
    amount NUMERIC(14,2),
    reference VARCHAR(40),
    active BOOLEAN,
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    score INTEGER,
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    branch_code VARCHAR(40),
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    due_date DATE,
    priority INTEGER,
    note VARCHAR(40),
    status VARCHAR(12),
    term INTEGER
);

CREATE INDEX ix_bundle_external_id ON pricing.bundle (external_id);
CREATE INDEX ix_bundle_expiry_date ON pricing.bundle (expiry_date);
