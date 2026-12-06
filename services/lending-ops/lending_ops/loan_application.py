"""LoanApplication in the lending domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class LoanApplication:
    id: str
    note: str | None = None
    score: int | None = None
    risk_band: str | None = None
    expiry_date: date | None = None
    attempts: int | None = None
    limit_amount: Decimal | None = None
    reason_code: str | None = None
    account_id: str | None = None
    approved_by: str | None = None
    term: int | None = None
    priority: int | None = None
    created_at: datetime | None = None
    fee_amount: Decimal | None = None
    updated_at: datetime | None = None
    channel: str | None = None
    branch_code: str | None = None
    rate_percent: Decimal | None = None
    customer_id: str | None = None
    reference: str | None = None
    due_date: date | None = None
    status: str | None = None
    amount: Decimal | None = None
    active: bool | None = None
    product_code: str | None = None
    external_id: str | None = None
    currency: str | None = None
    effective_date: date | None = None
    region: str | None = None
