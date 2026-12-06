CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.appointment (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    limit_amount NUMERIC(14,2),
    product_code VARCHAR(40),
    attempts INTEGER,
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    reference VARCHAR(40),
    expiry_date DATE,
    effective_date DATE,
    channel VARCHAR(12),
    reason_code VARCHAR(40),
    external_id VARCHAR(40),
    risk_band VARCHAR(12),
    due_date DATE,
    account_id VARCHAR(40),
    region VARCHAR(12),
    term INTEGER,
    note VARCHAR(40),
    approved_by VARCHAR(40),
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    score INTEGER,
    status VARCHAR(12),
    amount NUMERIC(14,2)
);

CREATE INDEX ix_appointment_product_code ON branch.appointment (product_code);
CREATE INDEX ix_appointment_branch_code ON branch.appointment (branch_code);
