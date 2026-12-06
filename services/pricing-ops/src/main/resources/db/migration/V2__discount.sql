CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.discount (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    reference VARCHAR(40),
    expiry_date DATE,
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    attempts INTEGER,
    product_code VARCHAR(40),
    note VARCHAR(40),
    customer_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    score INTEGER,
    active BOOLEAN,
    term INTEGER,
    risk_band VARCHAR(12),
    external_id VARCHAR(40),
    due_date DATE,
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    priority INTEGER,
    effective_date DATE,
    limit_amount NUMERIC(14,2),
    currency VARCHAR(40),
    region VARCHAR(12),
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_discount_branch_code ON pricing.discount (branch_code);
CREATE INDEX ix_discount_reference ON pricing.discount (reference);
