"""LiquidityPosition in the treasury domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class LiquidityPosition:
    id: str
    active: bool | None = None
    updated_at: datetime | None = None
    attempts: int | None = None
    customer_id: str | None = None
    product_code: str | None = None
    priority: int | None = None
    limit_amount: Decimal | None = None
    external_id: str | None = None
    note: str | None = None
    score: int | None = None
    fee_amount: Decimal | None = None
    effective_date: date | None = None
    account_id: str | None = None
    approved_by: str | None = None
    risk_band: str | None = None
    created_at: datetime | None = None
    branch_code: str | None = None
    amount: Decimal | None = None
    rate_percent: Decimal | None = None
    term: int | None = None
    reason_code: str | None = None
    region: str | None = None
    currency: str | None = None
    expiry_date: date | None = None
    reference: str | None = None
    channel: str | None = None
    status: str | None = None
    due_date: date | None = None
