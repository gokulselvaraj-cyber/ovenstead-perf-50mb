CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.discount (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    attempts INTEGER,
    limit_amount NUMERIC(14,2),
    external_id VARCHAR(40),
    score INTEGER,
    created_at TIMESTAMPTZ,
    term INTEGER,
    risk_band VARCHAR(12),
    active BOOLEAN,
    due_date DATE,
    note VARCHAR(40),
    reference VARCHAR(40),
    account_id VARCHAR(40),
    region VARCHAR(12),
    product_code VARCHAR(40),
    effective_date DATE,
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    priority INTEGER,
    channel VARCHAR(12),
    expiry_date DATE,
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_discount_branch_code ON pricing.discount (branch_code);
CREATE INDEX ix_discount_currency ON pricing.discount (currency);
