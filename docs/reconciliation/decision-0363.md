# Decision: reconciliation-batch-2

The nightly batch reconciles reconciliation totals with the ledger before 02:00. The service reads its configuration from the Helm values file for each environment.

## Context

reconciliation-batch-2 owns the reconciliation records and publishes a change event after every update. Thresholds come from the product owner and change through a pricing request. Alerts fire when the error rate is above 2% for ten minutes. reconciliation-batch-2 owns the reconciliation records and publishes a change event after every update. Alerts fire when the error rate is above 2% for ten minutes. On-call engineers should check the reconciliation-batch-2 dashboard before restarting pods.

## How it works

A rollback is a redeploy of the previous image tag; the database migrations are additive. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The nightly batch reconciles reconciliation totals with the ledger before 02:00. The service reads its configuration from the Helm values file for each environment. The nightly batch reconciles reconciliation totals with the ledger before 02:00.

## Operations

reconciliation-batch-2 owns the reconciliation records and publishes a change event after every update. Thresholds come from the product owner and change through a pricing request. A rollback is a redeploy of the previous image tag; the database migrations are additive. Thresholds come from the product owner and change through a pricing request. The service reads its configuration from the Helm values file for each environment. The service reads its configuration from the Helm values file for each environment.

## Open questions

Alerts fire when the error rate is above 2% for ten minutes. Thresholds come from the product owner and change through a pricing request. Thresholds come from the product owner and change through a pricing request. The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request. The service reads its configuration from the Helm values file for each environment.
