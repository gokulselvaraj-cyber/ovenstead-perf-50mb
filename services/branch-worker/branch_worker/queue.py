"""Queue in the branch domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Queue:
    id: str
    priority: int | None = None
    risk_band: str | None = None
    region: str | None = None
    status: str | None = None
    approved_by: str | None = None
    external_id: str | None = None
    branch_code: str | None = None
    channel: str | None = None
    rate_percent: Decimal | None = None
    customer_id: str | None = None
    limit_amount: Decimal | None = None
    product_code: str | None = None
    updated_at: datetime | None = None
    reason_code: str | None = None
    term: int | None = None
    note: str | None = None
    currency: str | None = None
    created_at: datetime | None = None
    amount: Decimal | None = None
    account_id: str | None = None
    reference: str | None = None
    expiry_date: date | None = None
    score: int | None = None
    effective_date: date | None = None
    attempts: int | None = None
    active: bool | None = None
    fee_amount: Decimal | None = None
    due_date: date | None = None
