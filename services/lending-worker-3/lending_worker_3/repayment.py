"""Repayment in the lending domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Repayment:
    id: str
    customer_id: str | None = None
    branch_code: str | None = None
    channel: str | None = None
    status: str | None = None
    updated_at: datetime | None = None
    effective_date: date | None = None
    risk_band: str | None = None
    product_code: str | None = None
    region: str | None = None
    priority: int | None = None
    amount: Decimal | None = None
    rate_percent: Decimal | None = None
    attempts: int | None = None
    reason_code: str | None = None
    external_id: str | None = None
    created_at: datetime | None = None
    note: str | None = None
    approved_by: str | None = None
    fee_amount: Decimal | None = None
    score: int | None = None
    account_id: str | None = None
    currency: str | None = None
    reference: str | None = None
    limit_amount: Decimal | None = None
    expiry_date: date | None = None
    due_date: date | None = None
    active: bool | None = None
    term: int | None = None
