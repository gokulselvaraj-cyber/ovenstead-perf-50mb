# Decision: branch-api

Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## Context

The nightly batch reconciles branch totals with the ledger before 02:00. Thresholds come from the product owner and change through a pricing request. A rollback is a redeploy of the previous image tag; the database migrations are additive. branch-api owns the branch records and publishes a change event after every update. Alerts fire when the error rate is above 2% for ten minutes. On-call engineers should check the branch-api dashboard before restarting pods.

## How it works

branch-api owns the branch records and publishes a change event after every update. Personal data is limited to identifiers; names and addresses stay in the customer service. The nightly batch reconciles branch totals with the ledger before 02:00. Alerts fire when the error rate is above 2% for ten minutes. The nightly batch reconciles branch totals with the ledger before 02:00. Retries use exponential back-off starting at 200 ms, three attempts at most.

## Operations

branch-api owns the branch records and publishes a change event after every update. Retries use exponential back-off starting at 200 ms, three attempts at most. Alerts fire when the error rate is above 2% for ten minutes. Retries use exponential back-off starting at 200 ms, three attempts at most. Personal data is limited to identifiers; names and addresses stay in the customer service. The nightly batch reconciles branch totals with the ledger before 02:00.

## Open questions

The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request. Retries use exponential back-off starting at 200 ms, three attempts at most. branch-api owns the branch records and publishes a change event after every update. Thresholds come from the product owner and change through a pricing request. Requests that fail validation return HTTP 422 with the rule codes listed in the service.
