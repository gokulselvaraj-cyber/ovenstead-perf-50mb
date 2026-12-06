CREATE SCHEMA IF NOT EXISTS mortgages;

CREATE TABLE mortgages.redemption (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    status VARCHAR(12),
    priority INTEGER,
    created_at TIMESTAMPTZ,
    branch_code VARCHAR(40),
    score INTEGER,
    due_date DATE,
    currency VARCHAR(40),
    expiry_date DATE,
    updated_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    term INTEGER,
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    amount NUMERIC(14,2),
    effective_date DATE,
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    active BOOLEAN,
    attempts INTEGER,
    reference VARCHAR(40),
    external_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    region VARCHAR(12)
);

CREATE INDEX ix_redemption_note ON mortgages.redemption (note);
CREATE INDEX ix_redemption_branch_code ON mortgages.redemption (branch_code);
