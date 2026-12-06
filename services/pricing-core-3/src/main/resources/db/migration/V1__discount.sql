CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.discount (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    score INTEGER,
    currency VARCHAR(40),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    note VARCHAR(40),
    term INTEGER,
    branch_code VARCHAR(40),
    active BOOLEAN,
    region VARCHAR(12),
    updated_at TIMESTAMPTZ,
    effective_date DATE,
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    due_date DATE,
    reference VARCHAR(40),
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_discount_reason_code ON pricing.discount (reason_code);
CREATE INDEX ix_discount_external_id ON pricing.discount (external_id);
