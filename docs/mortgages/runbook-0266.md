# Runbook: mortgages-rules-3

A rollback is a redeploy of the previous image tag; the database migrations are additive. Thresholds come from the product owner and change through a pricing request.

## Context

On-call engineers should check the mortgages-rules-3 dashboard before restarting pods. The service reads its configuration from the Helm values file for each environment. Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Alerts fire when the error rate is above 2% for ten minutes.

## How it works

Alerts fire when the error rate is above 2% for ten minutes. The nightly batch reconciles mortgages totals with the ledger before 02:00. The service reads its configuration from the Helm values file for each environment. The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request. Personal data is limited to identifiers; names and addresses stay in the customer service.

## Operations

Thresholds come from the product owner and change through a pricing request. The nightly batch reconciles mortgages totals with the ledger before 02:00. mortgages-rules-3 owns the mortgages records and publishes a change event after every update. A rollback is a redeploy of the previous image tag; the database migrations are additive. On-call engineers should check the mortgages-rules-3 dashboard before restarting pods. Retries use exponential back-off starting at 200 ms, three attempts at most.

## Open questions

A rollback is a redeploy of the previous image tag; the database migrations are additive. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The nightly batch reconciles mortgages totals with the ledger before 02:00. Alerts fire when the error rate is above 2% for ten minutes. On-call engineers should check the mortgages-rules-3 dashboard before restarting pods. Alerts fire when the error rate is above 2% for ten minutes.
