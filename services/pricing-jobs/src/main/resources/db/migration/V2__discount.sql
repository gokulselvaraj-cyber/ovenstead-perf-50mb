CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.discount (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    due_date DATE,
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    expiry_date DATE,
    channel VARCHAR(12),
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    term INTEGER,
    region VARCHAR(12),
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    account_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    score INTEGER,
    updated_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    attempts INTEGER,
    amount NUMERIC(14,2),
    active BOOLEAN,
    note VARCHAR(40),
    product_code VARCHAR(40),
    status VARCHAR(12)
);

CREATE INDEX ix_discount_currency ON pricing.discount (currency);
CREATE INDEX ix_discount_due_date ON pricing.discount (due_date);
