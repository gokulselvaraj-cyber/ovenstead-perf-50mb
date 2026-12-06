CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.redemption (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    reference VARCHAR(40),
    channel VARCHAR(12),
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    risk_band VARCHAR(12),
    score INTEGER,
    term INTEGER,
    priority INTEGER,
    note VARCHAR(40),
    attempts INTEGER,
    effective_date DATE,
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    amount NUMERIC(14,2),
    due_date DATE,
    rate_percent NUMERIC(6,3),
    approved_by VARCHAR(40),
    product_code VARCHAR(40),
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    region VARCHAR(12),
    expiry_date DATE
);

CREATE INDEX ix_redemption_branch_code ON mortgages.redemption (branch_code);
CREATE INDEX ix_redemption_customer_id ON mortgages.redemption (customer_id);
