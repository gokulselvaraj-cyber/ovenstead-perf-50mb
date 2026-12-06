"""Collateral in the lending domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Collateral:
    id: str
    status: str | None = None
    fee_amount: Decimal | None = None
    currency: str | None = None
    updated_at: datetime | None = None
    priority: int | None = None
    channel: str | None = None
    note: str | None = None
    active: bool | None = None
    risk_band: str | None = None
    branch_code: str | None = None
    effective_date: date | None = None
    limit_amount: Decimal | None = None
    rate_percent: Decimal | None = None
    attempts: int | None = None
    approved_by: str | None = None
    reason_code: str | None = None
    due_date: date | None = None
    term: int | None = None
    expiry_date: date | None = None
    reference: str | None = None
    customer_id: str | None = None
    external_id: str | None = None
    account_id: str | None = None
    product_code: str | None = None
    region: str | None = None
    score: int | None = None
    created_at: datetime | None = None
    amount: Decimal | None = None
