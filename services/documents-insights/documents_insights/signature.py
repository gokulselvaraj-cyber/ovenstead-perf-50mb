"""Signature in the documents domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Signature:
    id: str
    fee_amount: Decimal | None = None
    external_id: str | None = None
    updated_at: datetime | None = None
    attempts: int | None = None
    branch_code: str | None = None
    region: str | None = None
    rate_percent: Decimal | None = None
    expiry_date: date | None = None
    risk_band: str | None = None
    term: int | None = None
    created_at: datetime | None = None
    currency: str | None = None
    priority: int | None = None
    customer_id: str | None = None
    status: str | None = None
    channel: str | None = None
    effective_date: date | None = None
    active: bool | None = None
    reason_code: str | None = None
    due_date: date | None = None
    limit_amount: Decimal | None = None
    account_id: str | None = None
    approved_by: str | None = None
    product_code: str | None = None
    note: str | None = None
    score: int | None = None
    reference: str | None = None
    amount: Decimal | None = None
