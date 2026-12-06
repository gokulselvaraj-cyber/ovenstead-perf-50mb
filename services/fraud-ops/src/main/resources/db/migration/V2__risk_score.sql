CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.risk_score (
    id VARCHAR(36) PRIMARY KEY,
    fee_amount NUMERIC(14,2),
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    status VARCHAR(12),
    product_code VARCHAR(40),
    region VARCHAR(12),
    attempts INTEGER,
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    term INTEGER,
    customer_id VARCHAR(40),
    reason_code VARCHAR(40),
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    priority INTEGER,
    account_id VARCHAR(40),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    rate_percent NUMERIC(6,3),
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    score INTEGER,
    risk_band VARCHAR(12),
    expiry_date DATE,
    effective_date DATE,
    due_date DATE
);

CREATE INDEX ix_risk_score_currency ON fraud.risk_score (currency);
CREATE INDEX ix_risk_score_note ON fraud.risk_score (note);
