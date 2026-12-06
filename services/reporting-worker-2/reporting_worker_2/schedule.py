"""Schedule in the reporting domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Schedule:
    id: str
    term: int | None = None
    currency: str | None = None
    branch_code: str | None = None
    expiry_date: date | None = None
    note: str | None = None
    fee_amount: Decimal | None = None
    product_code: str | None = None
    status: str | None = None
    reason_code: str | None = None
    active: bool | None = None
    reference: str | None = None
    customer_id: str | None = None
    attempts: int | None = None
    due_date: date | None = None
    approved_by: str | None = None
    updated_at: datetime | None = None
    external_id: str | None = None
    risk_band: str | None = None
    channel: str | None = None
    rate_percent: Decimal | None = None
    amount: Decimal | None = None
    limit_amount: Decimal | None = None
    account_id: str | None = None
    created_at: datetime | None = None
    priority: int | None = None
    effective_date: date | None = None
    region: str | None = None
    score: int | None = None
