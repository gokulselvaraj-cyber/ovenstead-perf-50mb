# Design: disputes-jobs

On-call engineers should check the disputes-jobs dashboard before restarting pods. Retries use exponential back-off starting at 200 ms, three attempts at most.

## Context

disputes-jobs owns the disputes records and publishes a change event after every update. The nightly batch reconciles disputes totals with the ledger before 02:00. disputes-jobs owns the disputes records and publishes a change event after every update. disputes-jobs owns the disputes records and publishes a change event after every update. The service reads its configuration from the Helm values file for each environment. Alerts fire when the error rate is above 2% for ten minutes.

## How it works

Thresholds come from the product owner and change through a pricing request. A rollback is a redeploy of the previous image tag; the database migrations are additive. Alerts fire when the error rate is above 2% for ten minutes. Alerts fire when the error rate is above 2% for ten minutes. Retries use exponential back-off starting at 200 ms, three attempts at most. The service reads its configuration from the Helm values file for each environment.

## Operations

A rollback is a redeploy of the previous image tag; the database migrations are additive. Thresholds come from the product owner and change through a pricing request. The nightly batch reconciles disputes totals with the ledger before 02:00. The nightly batch reconciles disputes totals with the ledger before 02:00. The nightly batch reconciles disputes totals with the ledger before 02:00. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## Open questions

Retries use exponential back-off starting at 200 ms, three attempts at most. Thresholds come from the product owner and change through a pricing request. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Retries use exponential back-off starting at 200 ms, three attempts at most. On-call engineers should check the disputes-jobs dashboard before restarting pods.
