"""Repayment in the lending domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Repayment:
    id: str
    account_id: str | None = None
    limit_amount: Decimal | None = None
    term: int | None = None
    created_at: datetime | None = None
    reference: str | None = None
    attempts: int | None = None
    updated_at: datetime | None = None
    channel: str | None = None
    reason_code: str | None = None
    expiry_date: date | None = None
    amount: Decimal | None = None
    rate_percent: Decimal | None = None
    product_code: str | None = None
    risk_band: str | None = None
    status: str | None = None
    approved_by: str | None = None
    fee_amount: Decimal | None = None
    due_date: date | None = None
    note: str | None = None
    active: bool | None = None
    currency: str | None = None
    priority: int | None = None
    region: str | None = None
    branch_code: str | None = None
    customer_id: str | None = None
    external_id: str | None = None
    effective_date: date | None = None
    score: int | None = None
