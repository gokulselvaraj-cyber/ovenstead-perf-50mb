"""IdentityCheck in the onboarding domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class IdentityCheck:
    id: str
    risk_band: str | None = None
    approved_by: str | None = None
    created_at: datetime | None = None
    reference: str | None = None
    term: int | None = None
    region: str | None = None
    active: bool | None = None
    customer_id: str | None = None
    limit_amount: Decimal | None = None
    expiry_date: date | None = None
    amount: Decimal | None = None
    reason_code: str | None = None
    account_id: str | None = None
    attempts: int | None = None
    external_id: str | None = None
    fee_amount: Decimal | None = None
    note: str | None = None
    branch_code: str | None = None
    effective_date: date | None = None
    updated_at: datetime | None = None
    due_date: date | None = None
    channel: str | None = None
    score: int | None = None
    product_code: str | None = None
    currency: str | None = None
    status: str | None = None
    priority: int | None = None
    rate_percent: Decimal | None = None
