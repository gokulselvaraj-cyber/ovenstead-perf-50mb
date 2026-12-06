# Data flow: pricing-worker

The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request.

## Context

pricing-worker owns the pricing records and publishes a change event after every update. Personal data is limited to identifiers; names and addresses stay in the customer service. pricing-worker owns the pricing records and publishes a change event after every update. Retries use exponential back-off starting at 200 ms, three attempts at most. The nightly batch reconciles pricing totals with the ledger before 02:00. The nightly batch reconciles pricing totals with the ledger before 02:00.

## How it works

Requests that fail validation return HTTP 422 with the rule codes listed in the service. On-call engineers should check the pricing-worker dashboard before restarting pods. Alerts fire when the error rate is above 2% for ten minutes. Personal data is limited to identifiers; names and addresses stay in the customer service. Retries use exponential back-off starting at 200 ms, three attempts at most. The nightly batch reconciles pricing totals with the ledger before 02:00.

## Operations

The nightly batch reconciles pricing totals with the ledger before 02:00. Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive. A rollback is a redeploy of the previous image tag; the database migrations are additive. pricing-worker owns the pricing records and publishes a change event after every update. The nightly batch reconciles pricing totals with the ledger before 02:00.

## Open questions

The nightly batch reconciles pricing totals with the ledger before 02:00. The nightly batch reconciles pricing totals with the ledger before 02:00. Thresholds come from the product owner and change through a pricing request. Retries use exponential back-off starting at 200 ms, three attempts at most. Thresholds come from the product owner and change through a pricing request. Alerts fire when the error rate is above 2% for ten minutes.
