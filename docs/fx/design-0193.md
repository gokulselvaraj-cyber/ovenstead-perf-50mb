# Design: fx-worker

Alerts fire when the error rate is above 2% for ten minutes. On-call engineers should check the fx-worker dashboard before restarting pods.

## Context

The nightly batch reconciles fx totals with the ledger before 02:00. A rollback is a redeploy of the previous image tag; the database migrations are additive. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most. On-call engineers should check the fx-worker dashboard before restarting pods. fx-worker owns the fx records and publishes a change event after every update.

## How it works

On-call engineers should check the fx-worker dashboard before restarting pods. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The nightly batch reconciles fx totals with the ledger before 02:00. Alerts fire when the error rate is above 2% for ten minutes. The service reads its configuration from the Helm values file for each environment. The nightly batch reconciles fx totals with the ledger before 02:00.

## Operations

Retries use exponential back-off starting at 200 ms, three attempts at most. On-call engineers should check the fx-worker dashboard before restarting pods. Retries use exponential back-off starting at 200 ms, three attempts at most. fx-worker owns the fx records and publishes a change event after every update. The nightly batch reconciles fx totals with the ledger before 02:00. Alerts fire when the error rate is above 2% for ten minutes.

## Open questions

The nightly batch reconciles fx totals with the ledger before 02:00. On-call engineers should check the fx-worker dashboard before restarting pods. On-call engineers should check the fx-worker dashboard before restarting pods. The nightly batch reconciles fx totals with the ledger before 02:00. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Thresholds come from the product owner and change through a pricing request.
