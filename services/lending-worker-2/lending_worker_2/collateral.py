"""Collateral in the lending domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Collateral:
    id: str
    score: int | None = None
    currency: str | None = None
    effective_date: date | None = None
    channel: str | None = None
    status: str | None = None
    external_id: str | None = None
    due_date: date | None = None
    note: str | None = None
    created_at: datetime | None = None
    limit_amount: Decimal | None = None
    term: int | None = None
    account_id: str | None = None
    active: bool | None = None
    product_code: str | None = None
    reason_code: str | None = None
    amount: Decimal | None = None
    expiry_date: date | None = None
    region: str | None = None
    customer_id: str | None = None
    attempts: int | None = None
    rate_percent: Decimal | None = None
    branch_code: str | None = None
    updated_at: datetime | None = None
    risk_band: str | None = None
    approved_by: str | None = None
    fee_amount: Decimal | None = None
    priority: int | None = None
    reference: str | None = None
