"""Authorisation in the cards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Authorisation:
    id: str
    limit_amount: Decimal | None = None
    note: str | None = None
    branch_code: str | None = None
    expiry_date: date | None = None
    created_at: datetime | None = None
    amount: Decimal | None = None
    external_id: str | None = None
    risk_band: str | None = None
    account_id: str | None = None
    attempts: int | None = None
    effective_date: date | None = None
    customer_id: str | None = None
    priority: int | None = None
    status: str | None = None
    reference: str | None = None
    region: str | None = None
    fee_amount: Decimal | None = None
    due_date: date | None = None
    term: int | None = None
    reason_code: str | None = None
    updated_at: datetime | None = None
    channel: str | None = None
    score: int | None = None
    currency: str | None = None
    active: bool | None = None
    product_code: str | None = None
    rate_percent: Decimal | None = None
    approved_by: str | None = None
