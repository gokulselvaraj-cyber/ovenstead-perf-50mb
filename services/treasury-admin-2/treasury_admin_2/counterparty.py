"""Counterparty in the treasury domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Counterparty:
    id: str
    risk_band: str | None = None
    external_id: str | None = None
    account_id: str | None = None
    fee_amount: Decimal | None = None
    approved_by: str | None = None
    rate_percent: Decimal | None = None
    expiry_date: date | None = None
    term: int | None = None
    channel: str | None = None
    active: bool | None = None
    updated_at: datetime | None = None
    currency: str | None = None
    status: str | None = None
    created_at: datetime | None = None
    region: str | None = None
    note: str | None = None
    priority: int | None = None
    reason_code: str | None = None
    score: int | None = None
    product_code: str | None = None
    reference: str | None = None
    due_date: date | None = None
    amount: Decimal | None = None
    attempts: int | None = None
    effective_date: date | None = None
    limit_amount: Decimal | None = None
    customer_id: str | None = None
    branch_code: str | None = None
