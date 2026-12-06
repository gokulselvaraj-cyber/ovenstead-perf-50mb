CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.bundle (
    id VARCHAR(36) PRIMARY KEY,
    expiry_date DATE,
    channel VARCHAR(12),
    account_id VARCHAR(40),
    region VARCHAR(12),
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    score INTEGER,
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    reference VARCHAR(40),
    active BOOLEAN,
    effective_date DATE,
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    term INTEGER,
    attempts INTEGER,
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    note VARCHAR(40),
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    due_date DATE,
    customer_id VARCHAR(40),
    external_id VARCHAR(40)
);

CREATE INDEX ix_bundle_expiry_date ON pricing.bundle (expiry_date);
CREATE INDEX ix_bundle_account_id ON pricing.bundle (account_id);
