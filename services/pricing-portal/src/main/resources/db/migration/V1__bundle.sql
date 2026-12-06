CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.bundle (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    channel VARCHAR(12),
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    term INTEGER,
    expiry_date DATE,
    region VARCHAR(12),
    limit_amount NUMERIC(14,2),
    score INTEGER,
    due_date DATE,
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    attempts INTEGER,
    branch_code VARCHAR(40),
    note VARCHAR(40),
    priority INTEGER,
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    active BOOLEAN,
    risk_band VARCHAR(12),
    currency VARCHAR(40),
    reference VARCHAR(40)
);

CREATE INDEX ix_bundle_account_id ON pricing.bundle (account_id);
CREATE INDEX ix_bundle_customer_id ON pricing.bundle (customer_id);
