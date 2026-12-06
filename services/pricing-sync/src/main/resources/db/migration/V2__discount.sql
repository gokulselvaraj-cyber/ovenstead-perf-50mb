CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.discount (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    region VARCHAR(12),
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    attempts INTEGER,
    branch_code VARCHAR(40),
    term INTEGER,
    product_code VARCHAR(40),
    priority INTEGER,
    due_date DATE,
    channel VARCHAR(12),
    approved_by VARCHAR(40),
    note VARCHAR(40),
    customer_id VARCHAR(40),
    score INTEGER,
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    currency VARCHAR(40),
    active BOOLEAN
);

CREATE INDEX ix_discount_external_id ON pricing.discount (external_id);
CREATE INDEX ix_discount_effective_date ON pricing.discount (effective_date);
