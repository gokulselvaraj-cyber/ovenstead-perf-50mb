CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.product (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    effective_date DATE,
    expiry_date DATE,
    priority INTEGER,
    currency VARCHAR(40),
    due_date DATE,
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    status VARCHAR(12),
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    attempts INTEGER,
    approved_by VARCHAR(40),
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    term INTEGER,
    amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    score INTEGER,
    branch_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    active BOOLEAN,
    region VARCHAR(12)
);

CREATE INDEX ix_product_reference ON mortgages.product (reference);
CREATE INDEX ix_product_effective_date ON mortgages.product (effective_date);
