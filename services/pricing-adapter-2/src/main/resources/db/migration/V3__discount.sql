CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.discount (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    status VARCHAR(12),
    term INTEGER,
    priority INTEGER,
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    score INTEGER,
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    active BOOLEAN,
    note VARCHAR(40),
    due_date DATE,
    branch_code VARCHAR(40),
    region VARCHAR(12),
    amount NUMERIC(14,2),
    account_id VARCHAR(40),
    attempts INTEGER,
    reference VARCHAR(40),
    expiry_date DATE,
    customer_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    currency VARCHAR(40)
);

CREATE INDEX ix_discount_external_id ON pricing.discount (external_id);
CREATE INDEX ix_discount_approved_by ON pricing.discount (approved_by);
