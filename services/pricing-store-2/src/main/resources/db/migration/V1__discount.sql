CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.discount (
    id VARCHAR(36) PRIMARY KEY,
    effective_date DATE,
    expiry_date DATE,
    reason_code VARCHAR(40),
    priority INTEGER,
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    due_date DATE,
    product_code VARCHAR(40),
    status VARCHAR(12),
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    score INTEGER,
    term INTEGER,
    amount NUMERIC(14,2),
    region VARCHAR(12),
    active BOOLEAN,
    external_id VARCHAR(40),
    note VARCHAR(40),
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3),
    attempts INTEGER
);

CREATE INDEX ix_discount_effective_date ON pricing.discount (effective_date);
CREATE INDEX ix_discount_expiry_date ON pricing.discount (expiry_date);
