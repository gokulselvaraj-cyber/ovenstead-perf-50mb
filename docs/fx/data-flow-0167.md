# Data flow: fx-api

fx-api owns the fx records and publishes a change event after every update. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## Context

fx-api owns the fx records and publishes a change event after every update. Requests that fail validation return HTTP 422 with the rule codes listed in the service. On-call engineers should check the fx-api dashboard before restarting pods. The service reads its configuration from the Helm values file for each environment. Alerts fire when the error rate is above 2% for ten minutes. fx-api owns the fx records and publishes a change event after every update.

## How it works

The nightly batch reconciles fx totals with the ledger before 02:00. Alerts fire when the error rate is above 2% for ten minutes. Retries use exponential back-off starting at 200 ms, three attempts at most. Retries use exponential back-off starting at 200 ms, three attempts at most. The nightly batch reconciles fx totals with the ledger before 02:00. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## Operations

On-call engineers should check the fx-api dashboard before restarting pods. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Alerts fire when the error rate is above 2% for ten minutes. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Thresholds come from the product owner and change through a pricing request. The service reads its configuration from the Helm values file for each environment.

## Open questions

The nightly batch reconciles fx totals with the ledger before 02:00. Retries use exponential back-off starting at 200 ms, three attempts at most. Thresholds come from the product owner and change through a pricing request. The nightly batch reconciles fx totals with the ledger before 02:00. Requests that fail validation return HTTP 422 with the rule codes listed in the service. A rollback is a redeploy of the previous image tag; the database migrations are additive.
