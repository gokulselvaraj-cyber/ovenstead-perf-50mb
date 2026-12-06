# Runbook: treasury-api

Personal data is limited to identifiers; names and addresses stay in the customer service. treasury-api owns the treasury records and publishes a change event after every update.

## Context

The nightly batch reconciles treasury totals with the ledger before 02:00. A rollback is a redeploy of the previous image tag; the database migrations are additive. Retries use exponential back-off starting at 200 ms, three attempts at most. On-call engineers should check the treasury-api dashboard before restarting pods. The service reads its configuration from the Helm values file for each environment. Alerts fire when the error rate is above 2% for ten minutes.

## How it works

Alerts fire when the error rate is above 2% for ten minutes. A rollback is a redeploy of the previous image tag; the database migrations are additive. A rollback is a redeploy of the previous image tag; the database migrations are additive. Retries use exponential back-off starting at 200 ms, three attempts at most. Personal data is limited to identifiers; names and addresses stay in the customer service. The nightly batch reconciles treasury totals with the ledger before 02:00.

## Operations

Alerts fire when the error rate is above 2% for ten minutes. The service reads its configuration from the Helm values file for each environment. The nightly batch reconciles treasury totals with the ledger before 02:00. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The nightly batch reconciles treasury totals with the ledger before 02:00. Retries use exponential back-off starting at 200 ms, three attempts at most.

## Open questions

Requests that fail validation return HTTP 422 with the rule codes listed in the service. A rollback is a redeploy of the previous image tag; the database migrations are additive. The nightly batch reconciles treasury totals with the ledger before 02:00. Thresholds come from the product owner and change through a pricing request. Alerts fire when the error rate is above 2% for ten minutes. The nightly batch reconciles treasury totals with the ledger before 02:00.
