"""Product in the mortgages domain."""
from dataclasses import dataclass
from datetime import date, datetime
from decimal import Decimal


@dataclass
class Product:
    id: str
    rate_percent: Decimal | None = None
    due_date: date | None = None
    updated_at: datetime | None = None
    created_at: datetime | None = None
    priority: int | None = None
    note: str | None = None
    status: str | None = None
    effective_date: date | None = None
    risk_band: str | None = None
    product_code: str | None = None
    term: int | None = None
    channel: str | None = None
    reference: str | None = None
    external_id: str | None = None
    attempts: int | None = None
    reason_code: str | None = None
    limit_amount: Decimal | None = None
    account_id: str | None = None
    customer_id: str | None = None
    amount: Decimal | None = None
    expiry_date: date | None = None
    branch_code: str | None = None
    active: bool | None = None
    fee_amount: Decimal | None = None
    currency: str | None = None
    region: str | None = None
    approved_by: str | None = None
    score: int | None = None
