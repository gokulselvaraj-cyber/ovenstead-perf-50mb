"""Extract in the reporting domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Extract:
    id: str
    status: str | None = None
    rate_percent: Decimal | None = None
    note: str | None = None
    limit_amount: Decimal | None = None
    score: int | None = None
    fee_amount: Decimal | None = None
    effective_date: date | None = None
    due_date: date | None = None
    attempts: int | None = None
    priority: int | None = None
    risk_band: str | None = None
    region: str | None = None
    active: bool | None = None
    term: int | None = None
    created_at: datetime | None = None
    reason_code: str | None = None
    currency: str | None = None
    customer_id: str | None = None
    approved_by: str | None = None
    product_code: str | None = None
    branch_code: str | None = None
    external_id: str | None = None
    channel: str | None = None
    account_id: str | None = None
    updated_at: datetime | None = None
    expiry_date: date | None = None
    amount: Decimal | None = None
    reference: str | None = None
