"""Discount in the pricing domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Discount:
    id: str
    attempts: int | None = None
    amount: Decimal | None = None
    reason_code: str | None = None
    account_id: str | None = None
    effective_date: date | None = None
    score: int | None = None
    branch_code: str | None = None
    rate_percent: Decimal | None = None
    updated_at: datetime | None = None
    priority: int | None = None
    limit_amount: Decimal | None = None
    due_date: date | None = None
    channel: str | None = None
    reference: str | None = None
    product_code: str | None = None
    note: str | None = None
    external_id: str | None = None
    active: bool | None = None
    approved_by: str | None = None
    fee_amount: Decimal | None = None
    created_at: datetime | None = None
    region: str | None = None
    risk_band: str | None = None
    currency: str | None = None
    term: int | None = None
    customer_id: str | None = None
    expiry_date: date | None = None
    status: str | None = None
