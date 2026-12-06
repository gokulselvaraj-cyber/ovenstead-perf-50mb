# Design: savings-worker

Requests that fail validation return HTTP 422 with the rule codes listed in the service. The nightly batch reconciles savings totals with the ledger before 02:00.

## Context

A rollback is a redeploy of the previous image tag; the database migrations are additive. savings-worker owns the savings records and publishes a change event after every update. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The nightly batch reconciles savings totals with the ledger before 02:00. Personal data is limited to identifiers; names and addresses stay in the customer service. Retries use exponential back-off starting at 200 ms, three attempts at most.

## How it works

The service reads its configuration from the Helm values file for each environment. Retries use exponential back-off starting at 200 ms, three attempts at most. Personal data is limited to identifiers; names and addresses stay in the customer service. Personal data is limited to identifiers; names and addresses stay in the customer service. Personal data is limited to identifiers; names and addresses stay in the customer service. savings-worker owns the savings records and publishes a change event after every update.

## Operations

Thresholds come from the product owner and change through a pricing request. On-call engineers should check the savings-worker dashboard before restarting pods. Alerts fire when the error rate is above 2% for ten minutes. Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive. The nightly batch reconciles savings totals with the ledger before 02:00.

## Open questions

The service reads its configuration from the Helm values file for each environment. A rollback is a redeploy of the previous image tag; the database migrations are additive. The nightly batch reconciles savings totals with the ledger before 02:00. Requests that fail validation return HTTP 422 with the rule codes listed in the service. A rollback is a redeploy of the previous image tag; the database migrations are additive. A rollback is a redeploy of the previous image tag; the database migrations are additive.
