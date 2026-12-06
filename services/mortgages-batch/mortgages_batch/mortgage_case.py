"""MortgageCase in the mortgages domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class MortgageCase:
    id: str
    note: str | None = None
    risk_band: str | None = None
    reference: str | None = None
    currency: str | None = None
    branch_code: str | None = None
    effective_date: date | None = None
    region: str | None = None
    term: int | None = None
    score: int | None = None
    limit_amount: Decimal | None = None
    due_date: date | None = None
    customer_id: str | None = None
    expiry_date: date | None = None
    product_code: str | None = None
    updated_at: datetime | None = None
    account_id: str | None = None
    fee_amount: Decimal | None = None
    attempts: int | None = None
    channel: str | None = None
    priority: int | None = None
    approved_by: str | None = None
    reason_code: str | None = None
    rate_percent: Decimal | None = None
    external_id: str | None = None
    active: bool | None = None
    created_at: datetime | None = None
    amount: Decimal | None = None
    status: str | None = None
