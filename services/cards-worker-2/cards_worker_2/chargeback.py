"""Chargeback in the cards domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Chargeback:
    id: str
    approved_by: str | None = None
    fee_amount: Decimal | None = None
    currency: str | None = None
    updated_at: datetime | None = None
    reason_code: str | None = None
    product_code: str | None = None
    region: str | None = None
    limit_amount: Decimal | None = None
    branch_code: str | None = None
    rate_percent: Decimal | None = None
    effective_date: date | None = None
    amount: Decimal | None = None
    score: int | None = None
    reference: str | None = None
    priority: int | None = None
    channel: str | None = None
    account_id: str | None = None
    attempts: int | None = None
    external_id: str | None = None
    risk_band: str | None = None
    customer_id: str | None = None
    status: str | None = None
    expiry_date: date | None = None
    note: str | None = None
    active: bool | None = None
    created_at: datetime | None = None
    due_date: date | None = None
    term: int | None = None
