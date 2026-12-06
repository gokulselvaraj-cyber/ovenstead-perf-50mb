"""ControlTotal in the reconciliation domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class ControlTotal:
    id: str
    reason_code: str | None = None
    risk_band: str | None = None
    created_at: datetime | None = None
    account_id: str | None = None
    score: int | None = None
    approved_by: str | None = None
    channel: str | None = None
    limit_amount: Decimal | None = None
    product_code: str | None = None
    status: str | None = None
    effective_date: date | None = None
    updated_at: datetime | None = None
    term: int | None = None
    amount: Decimal | None = None
    customer_id: str | None = None
    note: str | None = None
    reference: str | None = None
    fee_amount: Decimal | None = None
    expiry_date: date | None = None
    branch_code: str | None = None
    rate_percent: Decimal | None = None
    attempts: int | None = None
    region: str | None = None
    external_id: str | None = None
    due_date: date | None = None
    currency: str | None = None
    priority: int | None = None
    active: bool | None = None
