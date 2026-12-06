CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.product (
    id VARCHAR(36) PRIMARY KEY,
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    note VARCHAR(40),
    expiry_date DATE,
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    effective_date DATE,
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    region VARCHAR(12),
    reason_code VARCHAR(40),
    term INTEGER,
    active BOOLEAN,
    due_date DATE,
    priority INTEGER,
    score INTEGER,
    channel VARCHAR(12),
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    amount NUMERIC(14,2)
);

CREATE INDEX ix_product_approved_by ON mortgages.product (approved_by);
CREATE INDEX ix_product_note ON mortgages.product (note);
