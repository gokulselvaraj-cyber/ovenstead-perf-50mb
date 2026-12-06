"""RiskScore in the fraud domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class RiskScore:
    id: str
    account_id: str | None = None
    active: bool | None = None
    status: str | None = None
    amount: Decimal | None = None
    product_code: str | None = None
    rate_percent: Decimal | None = None
    reference: str | None = None
    priority: int | None = None
    region: str | None = None
    attempts: int | None = None
    expiry_date: date | None = None
    note: str | None = None
    limit_amount: Decimal | None = None
    reason_code: str | None = None
    currency: str | None = None
    channel: str | None = None
    effective_date: date | None = None
    updated_at: datetime | None = None
    branch_code: str | None = None
    fee_amount: Decimal | None = None
    score: int | None = None
    risk_band: str | None = None
    external_id: str | None = None
    due_date: date | None = None
    approved_by: str | None = None
    customer_id: str | None = None
    term: int | None = None
    created_at: datetime | None = None
