CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.product (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    branch_code VARCHAR(40),
    effective_date DATE,
    expiry_date DATE,
    reason_code VARCHAR(40),
    due_date DATE,
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    score INTEGER,
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    active BOOLEAN,
    reference VARCHAR(40),
    term INTEGER,
    priority INTEGER,
    region VARCHAR(12),
    attempts INTEGER,
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    external_id VARCHAR(40),
    product_code VARCHAR(40),
    note VARCHAR(40),
    channel VARCHAR(12),
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    currency VARCHAR(40),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_product_branch_code ON mortgages.product (branch_code);
CREATE INDEX ix_product_effective_date ON mortgages.product (effective_date);
