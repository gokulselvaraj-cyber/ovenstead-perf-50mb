CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.discount (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    note VARCHAR(40),
    term INTEGER,
    approved_by VARCHAR(40),
    expiry_date DATE,
    branch_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    score INTEGER,
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    amount NUMERIC(14,2),
    attempts INTEGER,
    currency VARCHAR(40),
    region VARCHAR(12),
    due_date DATE,
    external_id VARCHAR(40),
    channel VARCHAR(12),
    effective_date DATE,
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_discount_reference ON pricing.discount (reference);
CREATE INDEX ix_discount_note ON pricing.discount (note);
