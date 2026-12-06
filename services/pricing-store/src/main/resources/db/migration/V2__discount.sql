CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.discount (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    active BOOLEAN,
    currency VARCHAR(40),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    due_date DATE,
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    effective_date DATE,
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    term INTEGER,
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    status VARCHAR(12),
    score INTEGER,
    customer_id VARCHAR(40),
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    attempts INTEGER,
    expiry_date DATE,
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    note VARCHAR(40)
);

CREATE INDEX ix_discount_branch_code ON pricing.discount (branch_code);
CREATE INDEX ix_discount_currency ON pricing.discount (currency);
