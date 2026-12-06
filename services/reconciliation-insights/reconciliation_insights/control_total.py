"""ControlTotal in the reconciliation domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class ControlTotal:
    id: str
    effective_date: date | None = None
    fee_amount: Decimal | None = None
    attempts: int | None = None
    limit_amount: Decimal | None = None
    reason_code: str | None = None
    risk_band: str | None = None
    priority: int | None = None
    expiry_date: date | None = None
    status: str | None = None
    due_date: date | None = None
    branch_code: str | None = None
    currency: str | None = None
    account_id: str | None = None
    region: str | None = None
    channel: str | None = None
    created_at: datetime | None = None
    customer_id: str | None = None
    external_id: str | None = None
    updated_at: datetime | None = None
    reference: str | None = None
    product_code: str | None = None
    score: int | None = None
    note: str | None = None
    term: int | None = None
    amount: Decimal | None = None
    rate_percent: Decimal | None = None
    active: bool | None = None
    approved_by: str | None = None
