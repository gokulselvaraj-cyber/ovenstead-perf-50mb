# Runbook: treasury-gateway-3

A rollback is a redeploy of the previous image tag; the database migrations are additive. Retries use exponential back-off starting at 200 ms, three attempts at most.

## Context

The nightly batch reconciles treasury totals with the ledger before 02:00. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Alerts fire when the error rate is above 2% for ten minutes. Personal data is limited to identifiers; names and addresses stay in the customer service. Alerts fire when the error rate is above 2% for ten minutes. The service reads its configuration from the Helm values file for each environment.

## How it works

Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most. Personal data is limited to identifiers; names and addresses stay in the customer service. The service reads its configuration from the Helm values file for each environment. Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## Operations

Alerts fire when the error rate is above 2% for ten minutes. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Personal data is limited to identifiers; names and addresses stay in the customer service. A rollback is a redeploy of the previous image tag; the database migrations are additive. Alerts fire when the error rate is above 2% for ten minutes. Personal data is limited to identifiers; names and addresses stay in the customer service.

## Open questions

treasury-gateway-3 owns the treasury records and publishes a change event after every update. Retries use exponential back-off starting at 200 ms, three attempts at most. Retries use exponential back-off starting at 200 ms, three attempts at most. Retries use exponential back-off starting at 200 ms, three attempts at most. treasury-gateway-3 owns the treasury records and publishes a change event after every update. Alerts fire when the error rate is above 2% for ten minutes.
