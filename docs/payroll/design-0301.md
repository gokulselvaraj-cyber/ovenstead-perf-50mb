# Design: payroll-admin-2

Thresholds come from the product owner and change through a pricing request. On-call engineers should check the payroll-admin-2 dashboard before restarting pods.

## Context

The service reads its configuration from the Helm values file for each environment. Personal data is limited to identifiers; names and addresses stay in the customer service. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Alerts fire when the error rate is above 2% for ten minutes. Personal data is limited to identifiers; names and addresses stay in the customer service. Alerts fire when the error rate is above 2% for ten minutes.

## How it works

The nightly batch reconciles payroll totals with the ledger before 02:00. On-call engineers should check the payroll-admin-2 dashboard before restarting pods. A rollback is a redeploy of the previous image tag; the database migrations are additive. On-call engineers should check the payroll-admin-2 dashboard before restarting pods. Alerts fire when the error rate is above 2% for ten minutes. payroll-admin-2 owns the payroll records and publishes a change event after every update.

## Operations

Retries use exponential back-off starting at 200 ms, three attempts at most. Thresholds come from the product owner and change through a pricing request. Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive. On-call engineers should check the payroll-admin-2 dashboard before restarting pods. Alerts fire when the error rate is above 2% for ten minutes.

## Open questions

Requests that fail validation return HTTP 422 with the rule codes listed in the service. payroll-admin-2 owns the payroll records and publishes a change event after every update. payroll-admin-2 owns the payroll records and publishes a change event after every update. Thresholds come from the product owner and change through a pricing request. The service reads its configuration from the Helm values file for each environment. The nightly batch reconciles payroll totals with the ledger before 02:00.
