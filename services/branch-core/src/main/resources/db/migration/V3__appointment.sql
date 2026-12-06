CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.appointment (
    id VARCHAR(36) PRIMARY KEY,
    status VARCHAR(12),
    updated_at TIMESTAMPTZ,
    account_id VARCHAR(40),
    term INTEGER,
    rate_percent NUMERIC(6,3),
    due_date DATE,
    approved_by VARCHAR(40),
    reason_code VARCHAR(40),
    currency VARCHAR(40),
    amount NUMERIC(14,2),
    external_id VARCHAR(40),
    expiry_date DATE,
    channel VARCHAR(12),
    reference VARCHAR(40),
    region VARCHAR(12),
    priority INTEGER,
    risk_band VARCHAR(12),
    customer_id VARCHAR(40),
    attempts INTEGER,
    score INTEGER,
    fee_amount NUMERIC(14,2),
    effective_date DATE,
    note VARCHAR(40),
    branch_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    active BOOLEAN,
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_appointment_account_id ON branch.appointment (account_id);
CREATE INDEX ix_appointment_due_date ON branch.appointment (due_date);
