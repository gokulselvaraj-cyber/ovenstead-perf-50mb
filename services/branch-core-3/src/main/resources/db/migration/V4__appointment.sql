CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.appointment (
    id VARCHAR(36) PRIMARY KEY,
    effective_date DATE,
    reason_code VARCHAR(40),
    active BOOLEAN,
    account_id VARCHAR(40),
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    fee_amount NUMERIC(14,2),
    amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    external_id VARCHAR(40),
    term INTEGER,
    note VARCHAR(40),
    due_date DATE,
    region VARCHAR(12),
    product_code VARCHAR(40),
    currency VARCHAR(40),
    priority INTEGER,
    customer_id VARCHAR(40),
    expiry_date DATE,
    branch_code VARCHAR(40),
    reference VARCHAR(40),
    score INTEGER,
    attempts INTEGER,
    status VARCHAR(12),
    approved_by VARCHAR(40)
);

CREATE INDEX ix_appointment_effective_date ON branch.appointment (effective_date);
CREATE INDEX ix_appointment_reason_code ON branch.appointment (reason_code);
