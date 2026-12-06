# Decision: insurance-events-4

On-call engineers should check the insurance-events-4 dashboard before restarting pods. The nightly batch reconciles insurance totals with the ledger before 02:00.

## Context

Alerts fire when the error rate is above 2% for ten minutes. A rollback is a redeploy of the previous image tag; the database migrations are additive. Thresholds come from the product owner and change through a pricing request. Requests that fail validation return HTTP 422 with the rule codes listed in the service. insurance-events-4 owns the insurance records and publishes a change event after every update. Personal data is limited to identifiers; names and addresses stay in the customer service.

## How it works

Requests that fail validation return HTTP 422 with the rule codes listed in the service. A rollback is a redeploy of the previous image tag; the database migrations are additive. A rollback is a redeploy of the previous image tag; the database migrations are additive. Retries use exponential back-off starting at 200 ms, three attempts at most. insurance-events-4 owns the insurance records and publishes a change event after every update. Personal data is limited to identifiers; names and addresses stay in the customer service.

## Operations

Personal data is limited to identifiers; names and addresses stay in the customer service. Personal data is limited to identifiers; names and addresses stay in the customer service. The nightly batch reconciles insurance totals with the ledger before 02:00. The service reads its configuration from the Helm values file for each environment. A rollback is a redeploy of the previous image tag; the database migrations are additive. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## Open questions

Thresholds come from the product owner and change through a pricing request. A rollback is a redeploy of the previous image tag; the database migrations are additive. The service reads its configuration from the Helm values file for each environment. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The service reads its configuration from the Helm values file for each environment. Retries use exponential back-off starting at 200 ms, three attempts at most.
