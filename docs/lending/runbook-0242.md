# Runbook: lending-gateway

The nightly batch reconciles lending totals with the ledger before 02:00. On-call engineers should check the lending-gateway dashboard before restarting pods.

## Context

The service reads its configuration from the Helm values file for each environment. lending-gateway owns the lending records and publishes a change event after every update. Alerts fire when the error rate is above 2% for ten minutes. The service reads its configuration from the Helm values file for each environment. The nightly batch reconciles lending totals with the ledger before 02:00. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## How it works

A rollback is a redeploy of the previous image tag; the database migrations are additive. The nightly batch reconciles lending totals with the ledger before 02:00. The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request. A rollback is a redeploy of the previous image tag; the database migrations are additive. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## Operations

A rollback is a redeploy of the previous image tag; the database migrations are additive. Alerts fire when the error rate is above 2% for ten minutes. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The nightly batch reconciles lending totals with the ledger before 02:00. The service reads its configuration from the Helm values file for each environment. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## Open questions

lending-gateway owns the lending records and publishes a change event after every update. Thresholds come from the product owner and change through a pricing request. lending-gateway owns the lending records and publishes a change event after every update. Thresholds come from the product owner and change through a pricing request. Retries use exponential back-off starting at 200 ms, three attempts at most. The nightly batch reconciles lending totals with the ledger before 02:00.
