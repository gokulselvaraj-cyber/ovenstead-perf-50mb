# Data flow: insurance-rules-3

Retries use exponential back-off starting at 200 ms, three attempts at most. On-call engineers should check the insurance-rules-3 dashboard before restarting pods.

## Context

The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive. On-call engineers should check the insurance-rules-3 dashboard before restarting pods.

## How it works

Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most. insurance-rules-3 owns the insurance records and publishes a change event after every update. Retries use exponential back-off starting at 200 ms, three attempts at most. Retries use exponential back-off starting at 200 ms, three attempts at most. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## Operations

The nightly batch reconciles insurance totals with the ledger before 02:00. insurance-rules-3 owns the insurance records and publishes a change event after every update. Personal data is limited to identifiers; names and addresses stay in the customer service. The service reads its configuration from the Helm values file for each environment. On-call engineers should check the insurance-rules-3 dashboard before restarting pods. The nightly batch reconciles insurance totals with the ledger before 02:00.

## Open questions

A rollback is a redeploy of the previous image tag; the database migrations are additive. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The nightly batch reconciles insurance totals with the ledger before 02:00. A rollback is a redeploy of the previous image tag; the database migrations are additive. The nightly batch reconciles insurance totals with the ledger before 02:00.
