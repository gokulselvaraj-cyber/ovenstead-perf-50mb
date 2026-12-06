# Data flow: payroll-ops-4

A rollback is a redeploy of the previous image tag; the database migrations are additive. The nightly batch reconciles payroll totals with the ledger before 02:00.

## Context

Thresholds come from the product owner and change through a pricing request. Retries use exponential back-off starting at 200 ms, three attempts at most. On-call engineers should check the payroll-ops-4 dashboard before restarting pods. The nightly batch reconciles payroll totals with the ledger before 02:00. payroll-ops-4 owns the payroll records and publishes a change event after every update. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## How it works

The service reads its configuration from the Helm values file for each environment. The service reads its configuration from the Helm values file for each environment. Personal data is limited to identifiers; names and addresses stay in the customer service. Thresholds come from the product owner and change through a pricing request. Personal data is limited to identifiers; names and addresses stay in the customer service. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## Operations

Personal data is limited to identifiers; names and addresses stay in the customer service. Personal data is limited to identifiers; names and addresses stay in the customer service. Retries use exponential back-off starting at 200 ms, three attempts at most. The nightly batch reconciles payroll totals with the ledger before 02:00. The service reads its configuration from the Helm values file for each environment. The service reads its configuration from the Helm values file for each environment.

## Open questions

Retries use exponential back-off starting at 200 ms, three attempts at most. Personal data is limited to identifiers; names and addresses stay in the customer service. A rollback is a redeploy of the previous image tag; the database migrations are additive. Personal data is limited to identifiers; names and addresses stay in the customer service. payroll-ops-4 owns the payroll records and publishes a change event after every update. On-call engineers should check the payroll-ops-4 dashboard before restarting pods.
