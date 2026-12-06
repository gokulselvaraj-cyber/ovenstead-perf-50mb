CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.discount (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    amount NUMERIC(14,2),
    active BOOLEAN,
    external_id VARCHAR(40),
    term INTEGER,
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    expiry_date DATE,
    reference VARCHAR(40),
    effective_date DATE,
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    note VARCHAR(40),
    channel VARCHAR(12),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    branch_code VARCHAR(40),
    score INTEGER,
    priority INTEGER,
    attempts INTEGER,
    status VARCHAR(12),
    due_date DATE,
    approved_by VARCHAR(40),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_discount_customer_id ON pricing.discount (customer_id);
CREATE INDEX ix_discount_account_id ON pricing.discount (account_id);
