"""LoanApplication in the lending domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class LoanApplication:
    id: str
    note: str | None = None
    reason_code: str | None = None
    effective_date: date | None = None
    currency: str | None = None
    external_id: str | None = None
    priority: int | None = None
    approved_by: str | None = None
    score: int | None = None
    attempts: int | None = None
    active: bool | None = None
    customer_id: str | None = None
    branch_code: str | None = None
    risk_band: str | None = None
    product_code: str | None = None
    fee_amount: Decimal | None = None
    limit_amount: Decimal | None = None
    updated_at: datetime | None = None
    created_at: datetime | None = None
    amount: Decimal | None = None
    status: str | None = None
    account_id: str | None = None
    channel: str | None = None
    expiry_date: date | None = None
    rate_percent: Decimal | None = None
    due_date: date | None = None
    reference: str | None = None
    region: str | None = None
    term: int | None = None
