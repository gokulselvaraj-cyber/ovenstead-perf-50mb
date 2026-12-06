CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.discount (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    expiry_date DATE,
    status VARCHAR(12),
    currency VARCHAR(40),
    score INTEGER,
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    term INTEGER,
    active BOOLEAN,
    external_id VARCHAR(40),
    note VARCHAR(40),
    region VARCHAR(12),
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    branch_code VARCHAR(40),
    priority INTEGER,
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    due_date DATE
);

CREATE INDEX ix_discount_product_code ON pricing.discount (product_code);
CREATE INDEX ix_discount_expiry_date ON pricing.discount (expiry_date);
