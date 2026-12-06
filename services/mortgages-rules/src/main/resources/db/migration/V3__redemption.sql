CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.redemption (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    channel VARCHAR(12),
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    priority INTEGER,
    due_date DATE,
    region VARCHAR(12),
    note VARCHAR(40),
    status VARCHAR(12),
    product_code VARCHAR(40),
    reference VARCHAR(40),
    attempts INTEGER,
    approved_by VARCHAR(40),
    external_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    effective_date DATE,
    reason_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    active BOOLEAN,
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    term INTEGER
);

CREATE INDEX ix_redemption_currency ON mortgages.redemption (currency);
CREATE INDEX ix_redemption_branch_code ON mortgages.redemption (branch_code);
