"""MortgageCase in the mortgages domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class MortgageCase:
    id: str
    limit_amount: Decimal | None = None
    term: int | None = None
    effective_date: date | None = None
    note: str | None = None
    reference: str | None = None
    rate_percent: Decimal | None = None
    branch_code: str | None = None
    score: int | None = None
    amount: Decimal | None = None
    priority: int | None = None
    attempts: int | None = None
    risk_band: str | None = None
    product_code: str | None = None
    active: bool | None = None
    expiry_date: date | None = None
    external_id: str | None = None
    due_date: date | None = None
    status: str | None = None
    updated_at: datetime | None = None
    fee_amount: Decimal | None = None
    created_at: datetime | None = None
    channel: str | None = None
    reason_code: str | None = None
    region: str | None = None
    approved_by: str | None = None
    currency: str | None = None
    account_id: str | None = None
    customer_id: str | None = None
