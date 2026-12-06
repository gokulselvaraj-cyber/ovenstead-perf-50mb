# Runbook: lending-admin-4

Retries use exponential back-off starting at 200 ms, three attempts at most. lending-admin-4 owns the lending records and publishes a change event after every update.

## Context

The nightly batch reconciles lending totals with the ledger before 02:00. Personal data is limited to identifiers; names and addresses stay in the customer service. Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive. Alerts fire when the error rate is above 2% for ten minutes. Retries use exponential back-off starting at 200 ms, three attempts at most.

## How it works

On-call engineers should check the lending-admin-4 dashboard before restarting pods. The nightly batch reconciles lending totals with the ledger before 02:00. The service reads its configuration from the Helm values file for each environment. A rollback is a redeploy of the previous image tag; the database migrations are additive. A rollback is a redeploy of the previous image tag; the database migrations are additive. Personal data is limited to identifiers; names and addresses stay in the customer service.

## Operations

lending-admin-4 owns the lending records and publishes a change event after every update. The service reads its configuration from the Helm values file for each environment. On-call engineers should check the lending-admin-4 dashboard before restarting pods. Retries use exponential back-off starting at 200 ms, three attempts at most. Alerts fire when the error rate is above 2% for ten minutes. Thresholds come from the product owner and change through a pricing request.

## Open questions

Alerts fire when the error rate is above 2% for ten minutes. Alerts fire when the error rate is above 2% for ten minutes. Alerts fire when the error rate is above 2% for ten minutes. Alerts fire when the error rate is above 2% for ten minutes. On-call engineers should check the lending-admin-4 dashboard before restarting pods. On-call engineers should check the lending-admin-4 dashboard before restarting pods.
