# Design: lending-worker-3

A rollback is a redeploy of the previous image tag; the database migrations are additive. On-call engineers should check the lending-worker-3 dashboard before restarting pods.

## Context

Personal data is limited to identifiers; names and addresses stay in the customer service. lending-worker-3 owns the lending records and publishes a change event after every update. A rollback is a redeploy of the previous image tag; the database migrations are additive. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Thresholds come from the product owner and change through a pricing request. Alerts fire when the error rate is above 2% for ten minutes.

## How it works

Thresholds come from the product owner and change through a pricing request. Thresholds come from the product owner and change through a pricing request. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The service reads its configuration from the Helm values file for each environment. lending-worker-3 owns the lending records and publishes a change event after every update. On-call engineers should check the lending-worker-3 dashboard before restarting pods.

## Operations

The service reads its configuration from the Helm values file for each environment. Alerts fire when the error rate is above 2% for ten minutes. lending-worker-3 owns the lending records and publishes a change event after every update. A rollback is a redeploy of the previous image tag; the database migrations are additive. lending-worker-3 owns the lending records and publishes a change event after every update. Retries use exponential back-off starting at 200 ms, three attempts at most.

## Open questions

Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most. The service reads its configuration from the Helm values file for each environment. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most. Personal data is limited to identifiers; names and addresses stay in the customer service.
