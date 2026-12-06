"""Chargeback in the cards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Chargeback:
    id: str
    reference: str | None = None
    product_code: str | None = None
    fee_amount: Decimal | None = None
    attempts: int | None = None
    branch_code: str | None = None
    amount: Decimal | None = None
    reason_code: str | None = None
    external_id: str | None = None
    limit_amount: Decimal | None = None
    priority: int | None = None
    currency: str | None = None
    score: int | None = None
    channel: str | None = None
    effective_date: date | None = None
    active: bool | None = None
    account_id: str | None = None
    created_at: datetime | None = None
    updated_at: datetime | None = None
    region: str | None = None
    term: int | None = None
    note: str | None = None
    risk_band: str | None = None
    status: str | None = None
    expiry_date: date | None = None
    customer_id: str | None = None
    approved_by: str | None = None
    due_date: date | None = None
    rate_percent: Decimal | None = None
