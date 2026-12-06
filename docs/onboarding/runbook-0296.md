# Runbook: onboarding-worker-2

The nightly batch reconciles onboarding totals with the ledger before 02:00. A rollback is a redeploy of the previous image tag; the database migrations are additive.

## Context

onboarding-worker-2 owns the onboarding records and publishes a change event after every update. A rollback is a redeploy of the previous image tag; the database migrations are additive. Personal data is limited to identifiers; names and addresses stay in the customer service. Requests that fail validation return HTTP 422 with the rule codes listed in the service. On-call engineers should check the onboarding-worker-2 dashboard before restarting pods. Thresholds come from the product owner and change through a pricing request.

## How it works

On-call engineers should check the onboarding-worker-2 dashboard before restarting pods. The service reads its configuration from the Helm values file for each environment. Retries use exponential back-off starting at 200 ms, three attempts at most. Alerts fire when the error rate is above 2% for ten minutes. The service reads its configuration from the Helm values file for each environment. The service reads its configuration from the Helm values file for each environment.

## Operations

onboarding-worker-2 owns the onboarding records and publishes a change event after every update. Thresholds come from the product owner and change through a pricing request. Alerts fire when the error rate is above 2% for ten minutes. onboarding-worker-2 owns the onboarding records and publishes a change event after every update. Thresholds come from the product owner and change through a pricing request. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## Open questions

A rollback is a redeploy of the previous image tag; the database migrations are additive. Personal data is limited to identifiers; names and addresses stay in the customer service. onboarding-worker-2 owns the onboarding records and publishes a change event after every update. A rollback is a redeploy of the previous image tag; the database migrations are additive. On-call engineers should check the onboarding-worker-2 dashboard before restarting pods. On-call engineers should check the onboarding-worker-2 dashboard before restarting pods.
