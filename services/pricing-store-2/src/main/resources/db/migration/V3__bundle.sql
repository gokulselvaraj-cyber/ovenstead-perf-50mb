CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.bundle (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    region VARCHAR(12),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    due_date DATE,
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    expiry_date DATE,
    reference VARCHAR(40),
    effective_date DATE,
    status VARCHAR(12),
    approved_by VARCHAR(40),
    priority INTEGER,
    attempts INTEGER,
    branch_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    active BOOLEAN,
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    term INTEGER,
    score INTEGER
);

CREATE INDEX ix_bundle_reason_code ON pricing.bundle (reason_code);
CREATE INDEX ix_bundle_customer_id ON pricing.bundle (customer_id);
