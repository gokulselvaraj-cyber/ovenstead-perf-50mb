# Design: insurance-store

Retries use exponential back-off starting at 200 ms, three attempts at most. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## Context

Alerts fire when the error rate is above 2% for ten minutes. insurance-store owns the insurance records and publishes a change event after every update. Retries use exponential back-off starting at 200 ms, three attempts at most. Personal data is limited to identifiers; names and addresses stay in the customer service. A rollback is a redeploy of the previous image tag; the database migrations are additive. Alerts fire when the error rate is above 2% for ten minutes.

## How it works

The service reads its configuration from the Helm values file for each environment. The nightly batch reconciles insurance totals with the ledger before 02:00. On-call engineers should check the insurance-store dashboard before restarting pods. The service reads its configuration from the Helm values file for each environment. Retries use exponential back-off starting at 200 ms, three attempts at most. Retries use exponential back-off starting at 200 ms, three attempts at most.

## Operations

Retries use exponential back-off starting at 200 ms, three attempts at most. The nightly batch reconciles insurance totals with the ledger before 02:00. On-call engineers should check the insurance-store dashboard before restarting pods. insurance-store owns the insurance records and publishes a change event after every update. The service reads its configuration from the Helm values file for each environment. On-call engineers should check the insurance-store dashboard before restarting pods.

## Open questions

A rollback is a redeploy of the previous image tag; the database migrations are additive. insurance-store owns the insurance records and publishes a change event after every update. The service reads its configuration from the Helm values file for each environment. The nightly batch reconciles insurance totals with the ledger before 02:00. A rollback is a redeploy of the previous image tag; the database migrations are additive. The nightly batch reconciles insurance totals with the ledger before 02:00.
