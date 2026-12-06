# Decision: treasury-insights

The service reads its configuration from the Helm values file for each environment. On-call engineers should check the treasury-insights dashboard before restarting pods.

## Context

A rollback is a redeploy of the previous image tag; the database migrations are additive. treasury-insights owns the treasury records and publishes a change event after every update. Personal data is limited to identifiers; names and addresses stay in the customer service. On-call engineers should check the treasury-insights dashboard before restarting pods. A rollback is a redeploy of the previous image tag; the database migrations are additive. The service reads its configuration from the Helm values file for each environment.

## How it works

Alerts fire when the error rate is above 2% for ten minutes. The service reads its configuration from the Helm values file for each environment. The nightly batch reconciles treasury totals with the ledger before 02:00. treasury-insights owns the treasury records and publishes a change event after every update. Retries use exponential back-off starting at 200 ms, three attempts at most. Retries use exponential back-off starting at 200 ms, three attempts at most.

## Operations

Thresholds come from the product owner and change through a pricing request. Requests that fail validation return HTTP 422 with the rule codes listed in the service. treasury-insights owns the treasury records and publishes a change event after every update. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The nightly batch reconciles treasury totals with the ledger before 02:00. The nightly batch reconciles treasury totals with the ledger before 02:00.

## Open questions

Requests that fail validation return HTTP 422 with the rule codes listed in the service. Thresholds come from the product owner and change through a pricing request. treasury-insights owns the treasury records and publishes a change event after every update. The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request. A rollback is a redeploy of the previous image tag; the database migrations are additive.
