"""Authorisation in the cards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Authorisation:
    id: str
    risk_band: str | None = None
    product_code: str | None = None
    effective_date: date | None = None
    score: int | None = None
    channel: str | None = None
    reference: str | None = None
    amount: Decimal | None = None
    approved_by: str | None = None
    active: bool | None = None
    attempts: int | None = None
    term: int | None = None
    external_id: str | None = None
    created_at: datetime | None = None
    branch_code: str | None = None
    customer_id: str | None = None
    priority: int | None = None
    rate_percent: Decimal | None = None
    reason_code: str | None = None
    currency: str | None = None
    updated_at: datetime | None = None
    expiry_date: date | None = None
    limit_amount: Decimal | None = None
    account_id: str | None = None
    note: str | None = None
    status: str | None = None
    fee_amount: Decimal | None = None
    due_date: date | None = None
    region: str | None = None
