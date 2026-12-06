CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.premium (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    due_date DATE,
    score INTEGER,
    note VARCHAR(40),
    attempts INTEGER,
    currency VARCHAR(40),
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    expiry_date DATE,
    customer_id VARCHAR(40),
    priority INTEGER,
    rate_percent NUMERIC(6,3),
    updated_at TIMESTAMPTZ,
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    active BOOLEAN,
    approved_by VARCHAR(40),
    effective_date DATE,
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    status VARCHAR(12),
    term INTEGER,
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    product_code VARCHAR(40)
);

CREATE INDEX ix_premium_due_date ON insurance.premium (due_date);
CREATE INDEX ix_premium_note ON insurance.premium (note);
