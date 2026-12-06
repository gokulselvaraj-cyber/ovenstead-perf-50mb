CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.bundle (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    channel VARCHAR(12),
    fee_amount NUMERIC(14,2),
    due_date DATE,
    expiry_date DATE,
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    score INTEGER,
    currency VARCHAR(40),
    reference VARCHAR(40),
    effective_date DATE,
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    priority INTEGER,
    branch_code VARCHAR(40),
    term INTEGER,
    status VARCHAR(12),
    risk_band VARCHAR(12),
    region VARCHAR(12),
    active BOOLEAN,
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    amount NUMERIC(14,2),
    product_code VARCHAR(40)
);

CREATE INDEX ix_bundle_reason_code ON pricing.bundle (reason_code);
CREATE INDEX ix_bundle_customer_id ON pricing.bundle (customer_id);
