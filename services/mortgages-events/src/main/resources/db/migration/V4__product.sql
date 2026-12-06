CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.product (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    expiry_date DATE,
    score INTEGER,
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    status VARCHAR(12),
    currency VARCHAR(40),
    due_date DATE,
    attempts INTEGER,
    channel VARCHAR(12),
    effective_date DATE,
    term INTEGER,
    reason_code VARCHAR(40),
    priority INTEGER,
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    region VARCHAR(12)
);

CREATE INDEX ix_product_product_code ON mortgages.product (product_code);
CREATE INDEX ix_product_expiry_date ON mortgages.product (expiry_date);
