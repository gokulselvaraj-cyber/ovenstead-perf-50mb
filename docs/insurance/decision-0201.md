# Decision: insurance-api-2

On-call engineers should check the insurance-api-2 dashboard before restarting pods. insurance-api-2 owns the insurance records and publishes a change event after every update.

## Context

Personal data is limited to identifiers; names and addresses stay in the customer service. Retries use exponential back-off starting at 200 ms, three attempts at most. Personal data is limited to identifiers; names and addresses stay in the customer service. Thresholds come from the product owner and change through a pricing request. insurance-api-2 owns the insurance records and publishes a change event after every update. Alerts fire when the error rate is above 2% for ten minutes.

## How it works

Retries use exponential back-off starting at 200 ms, three attempts at most. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most. The service reads its configuration from the Helm values file for each environment. A rollback is a redeploy of the previous image tag; the database migrations are additive. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## Operations

The nightly batch reconciles insurance totals with the ledger before 02:00. Thresholds come from the product owner and change through a pricing request. The service reads its configuration from the Helm values file for each environment. Retries use exponential back-off starting at 200 ms, three attempts at most. The service reads its configuration from the Helm values file for each environment. Retries use exponential back-off starting at 200 ms, three attempts at most.

## Open questions

The nightly batch reconciles insurance totals with the ledger before 02:00. Alerts fire when the error rate is above 2% for ten minutes. A rollback is a redeploy of the previous image tag; the database migrations are additive. The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request. Alerts fire when the error rate is above 2% for ten minutes.
