# Design: rewards-core-2

On-call engineers should check the rewards-core-2 dashboard before restarting pods. The nightly batch reconciles rewards totals with the ledger before 02:00.

## Context

A rollback is a redeploy of the previous image tag; the database migrations are additive. Retries use exponential back-off starting at 200 ms, three attempts at most. Thresholds come from the product owner and change through a pricing request. Personal data is limited to identifiers; names and addresses stay in the customer service. rewards-core-2 owns the rewards records and publishes a change event after every update. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## How it works

Retries use exponential back-off starting at 200 ms, three attempts at most. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Alerts fire when the error rate is above 2% for ten minutes. Alerts fire when the error rate is above 2% for ten minutes. Retries use exponential back-off starting at 200 ms, three attempts at most. Personal data is limited to identifiers; names and addresses stay in the customer service.

## Operations

On-call engineers should check the rewards-core-2 dashboard before restarting pods. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most. Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## Open questions

rewards-core-2 owns the rewards records and publishes a change event after every update. The nightly batch reconciles rewards totals with the ledger before 02:00. The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request. On-call engineers should check the rewards-core-2 dashboard before restarting pods. Alerts fire when the error rate is above 2% for ten minutes.
