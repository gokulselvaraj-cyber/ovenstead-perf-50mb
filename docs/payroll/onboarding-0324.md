# Onboarding: payroll-ops-5

Requests that fail validation return HTTP 422 with the rule codes listed in the service. Thresholds come from the product owner and change through a pricing request.

## Context

A rollback is a redeploy of the previous image tag; the database migrations are additive. payroll-ops-5 owns the payroll records and publishes a change event after every update. Retries use exponential back-off starting at 200 ms, three attempts at most. On-call engineers should check the payroll-ops-5 dashboard before restarting pods. The service reads its configuration from the Helm values file for each environment. The nightly batch reconciles payroll totals with the ledger before 02:00.

## How it works

payroll-ops-5 owns the payroll records and publishes a change event after every update. The service reads its configuration from the Helm values file for each environment. Requests that fail validation return HTTP 422 with the rule codes listed in the service. On-call engineers should check the payroll-ops-5 dashboard before restarting pods. A rollback is a redeploy of the previous image tag; the database migrations are additive. The nightly batch reconciles payroll totals with the ledger before 02:00.

## Operations

payroll-ops-5 owns the payroll records and publishes a change event after every update. Retries use exponential back-off starting at 200 ms, three attempts at most. The service reads its configuration from the Helm values file for each environment. The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request. Personal data is limited to identifiers; names and addresses stay in the customer service.

## Open questions

Alerts fire when the error rate is above 2% for ten minutes. The nightly batch reconciles payroll totals with the ledger before 02:00. Alerts fire when the error rate is above 2% for ten minutes. On-call engineers should check the payroll-ops-5 dashboard before restarting pods. The service reads its configuration from the Helm values file for each environment. The service reads its configuration from the Helm values file for each environment.
