# Data flow: rewards-worker

A rollback is a redeploy of the previous image tag; the database migrations are additive. rewards-worker owns the rewards records and publishes a change event after every update.

## Context

Alerts fire when the error rate is above 2% for ten minutes. The nightly batch reconciles rewards totals with the ledger before 02:00. Thresholds come from the product owner and change through a pricing request. rewards-worker owns the rewards records and publishes a change event after every update. The service reads its configuration from the Helm values file for each environment. Retries use exponential back-off starting at 200 ms, three attempts at most.

## How it works

A rollback is a redeploy of the previous image tag; the database migrations are additive. rewards-worker owns the rewards records and publishes a change event after every update. On-call engineers should check the rewards-worker dashboard before restarting pods. rewards-worker owns the rewards records and publishes a change event after every update. Personal data is limited to identifiers; names and addresses stay in the customer service. Retries use exponential back-off starting at 200 ms, three attempts at most.

## Operations

On-call engineers should check the rewards-worker dashboard before restarting pods. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Thresholds come from the product owner and change through a pricing request. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Alerts fire when the error rate is above 2% for ten minutes. Personal data is limited to identifiers; names and addresses stay in the customer service.

## Open questions

The service reads its configuration from the Helm values file for each environment. rewards-worker owns the rewards records and publishes a change event after every update. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The service reads its configuration from the Helm values file for each environment. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most.
