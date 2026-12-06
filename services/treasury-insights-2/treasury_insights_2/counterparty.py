"""Counterparty in the treasury domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Counterparty:
    id: str
    branch_code: str | None = None
    external_id: str | None = None
    due_date: date | None = None
    status: str | None = None
    expiry_date: date | None = None
    effective_date: date | None = None
    account_id: str | None = None
    currency: str | None = None
    term: int | None = None
    amount: Decimal | None = None
    note: str | None = None
    risk_band: str | None = None
    rate_percent: Decimal | None = None
    attempts: int | None = None
    limit_amount: Decimal | None = None
    reason_code: str | None = None
    created_at: datetime | None = None
    fee_amount: Decimal | None = None
    approved_by: str | None = None
    region: str | None = None
    reference: str | None = None
    active: bool | None = None
    priority: int | None = None
    score: int | None = None
    updated_at: datetime | None = None
    channel: str | None = None
    customer_id: str | None = None
    product_code: str | None = None
