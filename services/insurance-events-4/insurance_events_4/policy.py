"""Policy in the insurance domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Policy:
    id: str
    status: str | None = None
    attempts: int | None = None
    amount: Decimal | None = None
    reference: str | None = None
    fee_amount: Decimal | None = None
    account_id: str | None = None
    created_at: datetime | None = None
    expiry_date: date | None = None
    approved_by: str | None = None
    updated_at: datetime | None = None
    external_id: str | None = None
    channel: str | None = None
    note: str | None = None
    rate_percent: Decimal | None = None
    reason_code: str | None = None
    customer_id: str | None = None
    risk_band: str | None = None
    score: int | None = None
    term: int | None = None
    currency: str | None = None
    branch_code: str | None = None
    priority: int | None = None
    effective_date: date | None = None
    limit_amount: Decimal | None = None
    region: str | None = None
    active: bool | None = None
    due_date: date | None = None
    product_code: str | None = None
