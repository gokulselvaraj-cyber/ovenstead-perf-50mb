"""Signature in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Signature:
    id: str
    approved_by: str | None = None
    due_date: date | None = None
    priority: int | None = None
    score: int | None = None
    rate_percent: Decimal | None = None
    limit_amount: Decimal | None = None
    risk_band: str | None = None
    amount: Decimal | None = None
    product_code: str | None = None
    region: str | None = None
    active: bool | None = None
    term: int | None = None
    attempts: int | None = None
    external_id: str | None = None
    channel: str | None = None
    branch_code: str | None = None
    currency: str | None = None
    updated_at: datetime | None = None
    created_at: datetime | None = None
    expiry_date: date | None = None
    note: str | None = None
    status: str | None = None
    fee_amount: Decimal | None = None
    effective_date: date | None = None
    customer_id: str | None = None
    reference: str | None = None
    account_id: str | None = None
    reason_code: str | None = None
