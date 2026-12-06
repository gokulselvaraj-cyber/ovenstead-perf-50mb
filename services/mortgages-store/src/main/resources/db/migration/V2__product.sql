CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.product (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    risk_band VARCHAR(12),
    amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    active BOOLEAN,
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    currency VARCHAR(40),
    effective_date DATE,
    term INTEGER,
    note VARCHAR(40),
    expiry_date DATE,
    reference VARCHAR(40),
    account_id VARCHAR(40),
    attempts INTEGER,
    customer_id VARCHAR(40),
    external_id VARCHAR(40),
    due_date DATE,
    reason_code VARCHAR(40),
    score INTEGER,
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    channel VARCHAR(12),
    product_code VARCHAR(40)
);

CREATE INDEX ix_product_approved_by ON mortgages.product (approved_by);
CREATE INDEX ix_product_branch_code ON mortgages.product (branch_code);
