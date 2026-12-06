CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.product (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    effective_date DATE,
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    due_date DATE,
    term INTEGER,
    channel VARCHAR(12),
    priority INTEGER,
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    note VARCHAR(40),
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    product_code VARCHAR(40),
    score INTEGER,
    reason_code VARCHAR(40),
    region VARCHAR(12),
    reference VARCHAR(40),
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    expiry_date DATE,
    status VARCHAR(12),
    external_id VARCHAR(40),
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_product_effective_date ON mortgages.product (effective_date);
CREATE INDEX ix_product_currency ON mortgages.product (currency);
