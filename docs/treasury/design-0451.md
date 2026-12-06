# Design: treasury-core

Retries use exponential back-off starting at 200 ms, three attempts at most. Retries use exponential back-off starting at 200 ms, three attempts at most.

## Context

Requests that fail validation return HTTP 422 with the rule codes listed in the service. Thresholds come from the product owner and change through a pricing request. Retries use exponential back-off starting at 200 ms, three attempts at most. Alerts fire when the error rate is above 2% for ten minutes. treasury-core owns the treasury records and publishes a change event after every update. The nightly batch reconciles treasury totals with the ledger before 02:00.

## How it works

treasury-core owns the treasury records and publishes a change event after every update. The service reads its configuration from the Helm values file for each environment. Requests that fail validation return HTTP 422 with the rule codes listed in the service. A rollback is a redeploy of the previous image tag; the database migrations are additive. A rollback is a redeploy of the previous image tag; the database migrations are additive. The nightly batch reconciles treasury totals with the ledger before 02:00.

## Operations

Alerts fire when the error rate is above 2% for ten minutes. A rollback is a redeploy of the previous image tag; the database migrations are additive. The service reads its configuration from the Helm values file for each environment. Retries use exponential back-off starting at 200 ms, three attempts at most. A rollback is a redeploy of the previous image tag; the database migrations are additive. treasury-core owns the treasury records and publishes a change event after every update.

## Open questions

The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request. Personal data is limited to identifiers; names and addresses stay in the customer service. Personal data is limited to identifiers; names and addresses stay in the customer service. The service reads its configuration from the Helm values file for each environment. The service reads its configuration from the Helm values file for each environment.
