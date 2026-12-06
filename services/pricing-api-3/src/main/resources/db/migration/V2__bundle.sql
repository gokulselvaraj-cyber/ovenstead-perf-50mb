CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.bundle (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    region VARCHAR(12),
    customer_id VARCHAR(40),
    attempts INTEGER,
    product_code VARCHAR(40),
    score INTEGER,
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    term INTEGER,
    effective_date DATE,
    due_date DATE,
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    currency VARCHAR(40),
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    channel VARCHAR(12),
    active BOOLEAN,
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    account_id VARCHAR(40),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    note VARCHAR(40)
);

CREATE INDEX ix_bundle_reason_code ON pricing.bundle (reason_code);
CREATE INDEX ix_bundle_customer_id ON pricing.bundle (customer_id);
