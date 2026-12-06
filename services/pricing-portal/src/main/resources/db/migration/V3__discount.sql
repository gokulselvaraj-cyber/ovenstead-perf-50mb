CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.discount (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    attempts INTEGER,
    product_code VARCHAR(40),
    effective_date DATE,
    active BOOLEAN,
    score INTEGER,
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    status VARCHAR(12),
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    note VARCHAR(40),
    account_id VARCHAR(40),
    term INTEGER,
    channel VARCHAR(12),
    reference VARCHAR(40),
    due_date DATE,
    created_at TIMESTAMPTZ,
    expiry_date DATE,
    region VARCHAR(12),
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_discount_reason_code ON pricing.discount (reason_code);
CREATE INDEX ix_discount_product_code ON pricing.discount (product_code);
