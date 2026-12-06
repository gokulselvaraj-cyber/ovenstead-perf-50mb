"""LoanApplication in the lending domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class LoanApplication:
    id: str
    priority: int | None = None
    risk_band: str | None = None
    term: int | None = None
    reference: str | None = None
    branch_code: str | None = None
    external_id: str | None = None
    score: int | None = None
    created_at: datetime | None = None
    rate_percent: Decimal | None = None
    due_date: date | None = None
    approved_by: str | None = None
    limit_amount: Decimal | None = None
    product_code: str | None = None
    account_id: str | None = None
    active: bool | None = None
    effective_date: date | None = None
    updated_at: datetime | None = None
    customer_id: str | None = None
    note: str | None = None
    reason_code: str | None = None
    status: str | None = None
    region: str | None = None
    attempts: int | None = None
    channel: str | None = None
    fee_amount: Decimal | None = None
    expiry_date: date | None = None
    amount: Decimal | None = None
    currency: str | None = None
