# Data flow: fraud-core-3

Retries use exponential back-off starting at 200 ms, three attempts at most. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## Context

fraud-core-3 owns the fraud records and publishes a change event after every update. Alerts fire when the error rate is above 2% for ten minutes. Retries use exponential back-off starting at 200 ms, three attempts at most. fraud-core-3 owns the fraud records and publishes a change event after every update. Personal data is limited to identifiers; names and addresses stay in the customer service. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## How it works

Thresholds come from the product owner and change through a pricing request. The nightly batch reconciles fraud totals with the ledger before 02:00. Alerts fire when the error rate is above 2% for ten minutes. The nightly batch reconciles fraud totals with the ledger before 02:00. On-call engineers should check the fraud-core-3 dashboard before restarting pods. On-call engineers should check the fraud-core-3 dashboard before restarting pods.

## Operations

The service reads its configuration from the Helm values file for each environment. fraud-core-3 owns the fraud records and publishes a change event after every update. Personal data is limited to identifiers; names and addresses stay in the customer service. The nightly batch reconciles fraud totals with the ledger before 02:00. Personal data is limited to identifiers; names and addresses stay in the customer service. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## Open questions

Thresholds come from the product owner and change through a pricing request. Retries use exponential back-off starting at 200 ms, three attempts at most. On-call engineers should check the fraud-core-3 dashboard before restarting pods. Personal data is limited to identifiers; names and addresses stay in the customer service. Alerts fire when the error rate is above 2% for ten minutes. The service reads its configuration from the Helm values file for each environment.
