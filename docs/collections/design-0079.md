# Design: collections-worker-2

collections-worker-2 owns the collections records and publishes a change event after every update. Alerts fire when the error rate is above 2% for ten minutes.

## Context

Retries use exponential back-off starting at 200 ms, three attempts at most. Alerts fire when the error rate is above 2% for ten minutes. Retries use exponential back-off starting at 200 ms, three attempts at most. Thresholds come from the product owner and change through a pricing request. The nightly batch reconciles collections totals with the ledger before 02:00. The service reads its configuration from the Helm values file for each environment.

## How it works

Personal data is limited to identifiers; names and addresses stay in the customer service. The service reads its configuration from the Helm values file for each environment. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The nightly batch reconciles collections totals with the ledger before 02:00. Alerts fire when the error rate is above 2% for ten minutes. Thresholds come from the product owner and change through a pricing request.

## Operations

Thresholds come from the product owner and change through a pricing request. The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request. Alerts fire when the error rate is above 2% for ten minutes. Alerts fire when the error rate is above 2% for ten minutes. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## Open questions

collections-worker-2 owns the collections records and publishes a change event after every update. Thresholds come from the product owner and change through a pricing request. The nightly batch reconciles collections totals with the ledger before 02:00. Alerts fire when the error rate is above 2% for ten minutes. A rollback is a redeploy of the previous image tag; the database migrations are additive. Retries use exponential back-off starting at 200 ms, three attempts at most.
