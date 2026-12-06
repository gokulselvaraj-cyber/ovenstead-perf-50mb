CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.redemption (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    channel VARCHAR(12),
    region VARCHAR(12),
    product_code VARCHAR(40),
    status VARCHAR(12),
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    effective_date DATE,
    customer_id VARCHAR(40),
    term INTEGER,
    attempts INTEGER,
    active BOOLEAN,
    due_date DATE,
    external_id VARCHAR(40),
    note VARCHAR(40),
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    score INTEGER,
    reference VARCHAR(40),
    rate_percent NUMERIC(6,3),
    expiry_date DATE
);

CREATE INDEX ix_redemption_branch_code ON mortgages.redemption (branch_code);
CREATE INDEX ix_redemption_currency ON mortgages.redemption (currency);
