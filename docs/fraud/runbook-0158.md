# Runbook: fraud-worker

Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## Context

Thresholds come from the product owner and change through a pricing request. Alerts fire when the error rate is above 2% for ten minutes. fraud-worker owns the fraud records and publishes a change event after every update. fraud-worker owns the fraud records and publishes a change event after every update. Retries use exponential back-off starting at 200 ms, three attempts at most. The nightly batch reconciles fraud totals with the ledger before 02:00.

## How it works

On-call engineers should check the fraud-worker dashboard before restarting pods. Personal data is limited to identifiers; names and addresses stay in the customer service. A rollback is a redeploy of the previous image tag; the database migrations are additive. The nightly batch reconciles fraud totals with the ledger before 02:00. Personal data is limited to identifiers; names and addresses stay in the customer service. Thresholds come from the product owner and change through a pricing request.

## Operations

The nightly batch reconciles fraud totals with the ledger before 02:00. Thresholds come from the product owner and change through a pricing request. Personal data is limited to identifiers; names and addresses stay in the customer service. Requests that fail validation return HTTP 422 with the rule codes listed in the service. fraud-worker owns the fraud records and publishes a change event after every update. fraud-worker owns the fraud records and publishes a change event after every update.

## Open questions

Personal data is limited to identifiers; names and addresses stay in the customer service. A rollback is a redeploy of the previous image tag; the database migrations are additive. fraud-worker owns the fraud records and publishes a change event after every update. Thresholds come from the product owner and change through a pricing request. fraud-worker owns the fraud records and publishes a change event after every update. Personal data is limited to identifiers; names and addresses stay in the customer service.
