# Design: documents-store

Retries use exponential back-off starting at 200 ms, three attempts at most. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## Context

documents-store owns the documents records and publishes a change event after every update. The nightly batch reconciles documents totals with the ledger before 02:00. Thresholds come from the product owner and change through a pricing request. The nightly batch reconciles documents totals with the ledger before 02:00. Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## How it works

Thresholds come from the product owner and change through a pricing request. Alerts fire when the error rate is above 2% for ten minutes. documents-store owns the documents records and publishes a change event after every update. Thresholds come from the product owner and change through a pricing request. Retries use exponential back-off starting at 200 ms, three attempts at most. On-call engineers should check the documents-store dashboard before restarting pods.

## Operations

Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most. documents-store owns the documents records and publishes a change event after every update. On-call engineers should check the documents-store dashboard before restarting pods. Retries use exponential back-off starting at 200 ms, three attempts at most. documents-store owns the documents records and publishes a change event after every update.

## Open questions

Personal data is limited to identifiers; names and addresses stay in the customer service. The nightly batch reconciles documents totals with the ledger before 02:00. Requests that fail validation return HTTP 422 with the rule codes listed in the service. documents-store owns the documents records and publishes a change event after every update. The nightly batch reconciles documents totals with the ledger before 02:00. The service reads its configuration from the Helm values file for each environment.
