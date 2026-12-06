CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.product (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    amount NUMERIC(14,2),
    priority INTEGER,
    account_id VARCHAR(40),
    region VARCHAR(12),
    approved_by VARCHAR(40),
    expiry_date DATE,
    risk_band VARCHAR(12),
    status VARCHAR(12),
    currency VARCHAR(40),
    product_code VARCHAR(40),
    reason_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    term INTEGER,
    created_at TIMESTAMPTZ,
    due_date DATE,
    fee_amount NUMERIC(14,2),
    note VARCHAR(40),
    rate_percent NUMERIC(6,3),
    score INTEGER,
    external_id VARCHAR(40),
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    branch_code VARCHAR(40),
    attempts INTEGER,
    channel VARCHAR(12)
);

CREATE INDEX ix_product_effective_date ON mortgages.product (effective_date);
CREATE INDEX ix_product_account_id ON mortgages.product (account_id);
