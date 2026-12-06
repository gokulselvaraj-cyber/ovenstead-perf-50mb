CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.savings_goal (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    updated_at TIMESTAMPTZ,
    term INTEGER,
    attempts INTEGER,
    product_code VARCHAR(40),
    effective_date DATE,
    expiry_date DATE,
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    account_id VARCHAR(40),
    external_id VARCHAR(40),
    score INTEGER,
    status VARCHAR(12),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    due_date DATE,
    region VARCHAR(12),
    risk_band VARCHAR(12),
    active BOOLEAN,
    channel VARCHAR(12),
    fee_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    priority INTEGER
);

CREATE INDEX ix_savings_goal_note ON savings.savings_goal (note);
CREATE INDEX ix_savings_goal_product_code ON savings.savings_goal (product_code);
