# Design: lending-portal

lending-portal owns the lending records and publishes a change event after every update. The nightly batch reconciles lending totals with the ledger before 02:00.

## Context

lending-portal owns the lending records and publishes a change event after every update. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most. The nightly batch reconciles lending totals with the ledger before 02:00. Retries use exponential back-off starting at 200 ms, three attempts at most. Thresholds come from the product owner and change through a pricing request.

## How it works

Thresholds come from the product owner and change through a pricing request. Personal data is limited to identifiers; names and addresses stay in the customer service. Personal data is limited to identifiers; names and addresses stay in the customer service. Alerts fire when the error rate is above 2% for ten minutes. The service reads its configuration from the Helm values file for each environment. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## Operations

The service reads its configuration from the Helm values file for each environment. The service reads its configuration from the Helm values file for each environment. lending-portal owns the lending records and publishes a change event after every update. On-call engineers should check the lending-portal dashboard before restarting pods. The service reads its configuration from the Helm values file for each environment. On-call engineers should check the lending-portal dashboard before restarting pods.

## Open questions

Personal data is limited to identifiers; names and addresses stay in the customer service. The nightly batch reconciles lending totals with the ledger before 02:00. A rollback is a redeploy of the previous image tag; the database migrations are additive. Retries use exponential back-off starting at 200 ms, three attempts at most. lending-portal owns the lending records and publishes a change event after every update. Retries use exponential back-off starting at 200 ms, three attempts at most.
