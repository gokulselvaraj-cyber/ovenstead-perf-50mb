"""MortgageCase in the mortgages domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class MortgageCase:
    id: str
    branch_code: str | None = None
    region: str | None = None
    account_id: str | None = None
    currency: str | None = None
    risk_band: str | None = None
    effective_date: date | None = None
    customer_id: str | None = None
    fee_amount: Decimal | None = None
    reason_code: str | None = None
    channel: str | None = None
    rate_percent: Decimal | None = None
    due_date: date | None = None
    updated_at: datetime | None = None
    priority: int | None = None
    note: str | None = None
    created_at: datetime | None = None
    active: bool | None = None
    score: int | None = None
    limit_amount: Decimal | None = None
    amount: Decimal | None = None
    approved_by: str | None = None
    reference: str | None = None
    external_id: str | None = None
    status: str | None = None
    attempts: int | None = None
    expiry_date: date | None = None
    product_code: str | None = None
    term: int | None = None
