CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.redemption (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    reference VARCHAR(40),
    priority INTEGER,
    fee_amount NUMERIC(14,2),
    channel VARCHAR(12),
    score INTEGER,
    reason_code VARCHAR(40),
    term INTEGER,
    product_code VARCHAR(40),
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3),
    region VARCHAR(12),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    due_date DATE,
    branch_code VARCHAR(40),
    expiry_date DATE,
    active BOOLEAN,
    external_id VARCHAR(40),
    note VARCHAR(40),
    effective_date DATE,
    status VARCHAR(12)
);

CREATE INDEX ix_redemption_account_id ON mortgages.redemption (account_id);
CREATE INDEX ix_redemption_approved_by ON mortgages.redemption (approved_by);
