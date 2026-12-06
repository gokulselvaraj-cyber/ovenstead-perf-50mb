CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.valuation (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    status VARCHAR(12),
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    priority INTEGER,
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    term INTEGER,
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    attempts INTEGER,
    reference VARCHAR(40),
    reason_code VARCHAR(40),
    expiry_date DATE,
    due_date DATE,
    region VARCHAR(12),
    score INTEGER,
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_valuation_note ON mortgages.valuation (note);
CREATE INDEX ix_valuation_branch_code ON mortgages.valuation (branch_code);
