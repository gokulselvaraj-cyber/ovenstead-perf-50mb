"""WriteOff in the collections domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class WriteOff:
    id: str
    customer_id: str | None = None
    due_date: date | None = None
    risk_band: str | None = None
    reason_code: str | None = None
    active: bool | None = None
    product_code: str | None = None
    effective_date: date | None = None
    limit_amount: Decimal | None = None
    fee_amount: Decimal | None = None
    expiry_date: date | None = None
    term: int | None = None
    attempts: int | None = None
    branch_code: str | None = None
    priority: int | None = None
    reference: str | None = None
    channel: str | None = None
    external_id: str | None = None
    status: str | None = None
    region: str | None = None
    rate_percent: Decimal | None = None
    note: str | None = None
    amount: Decimal | None = None
    currency: str | None = None
    updated_at: datetime | None = None
    approved_by: str | None = None
    created_at: datetime | None = None
    account_id: str | None = None
    score: int | None = None
