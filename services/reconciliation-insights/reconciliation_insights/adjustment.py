"""Adjustment in the reconciliation domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Adjustment:
    id: str
    updated_at: datetime | None = None
    reference: str | None = None
    approved_by: str | None = None
    branch_code: str | None = None
    active: bool | None = None
    due_date: date | None = None
    customer_id: str | None = None
    term: int | None = None
    score: int | None = None
    fee_amount: Decimal | None = None
    account_id: str | None = None
    external_id: str | None = None
    risk_band: str | None = None
    product_code: str | None = None
    limit_amount: Decimal | None = None
    expiry_date: date | None = None
    currency: str | None = None
    effective_date: date | None = None
    rate_percent: Decimal | None = None
    note: str | None = None
    status: str | None = None
    reason_code: str | None = None
    region: str | None = None
    channel: str | None = None
    priority: int | None = None
    created_at: datetime | None = None
    attempts: int | None = None
    amount: Decimal | None = None
