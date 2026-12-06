# Design: lending-adapter

The nightly batch reconciles lending totals with the ledger before 02:00. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## Context

On-call engineers should check the lending-adapter dashboard before restarting pods. Alerts fire when the error rate is above 2% for ten minutes. lending-adapter owns the lending records and publishes a change event after every update. A rollback is a redeploy of the previous image tag; the database migrations are additive. The service reads its configuration from the Helm values file for each environment. Requests that fail validation return HTTP 422 with the rule codes listed in the service.

## How it works

lending-adapter owns the lending records and publishes a change event after every update. On-call engineers should check the lending-adapter dashboard before restarting pods. The service reads its configuration from the Helm values file for each environment. Thresholds come from the product owner and change through a pricing request. Thresholds come from the product owner and change through a pricing request. The service reads its configuration from the Helm values file for each environment.

## Operations

A rollback is a redeploy of the previous image tag; the database migrations are additive. The service reads its configuration from the Helm values file for each environment. On-call engineers should check the lending-adapter dashboard before restarting pods. On-call engineers should check the lending-adapter dashboard before restarting pods. lending-adapter owns the lending records and publishes a change event after every update. The service reads its configuration from the Helm values file for each environment.

## Open questions

The service reads its configuration from the Helm values file for each environment. lending-adapter owns the lending records and publishes a change event after every update. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Personal data is limited to identifiers; names and addresses stay in the customer service. A rollback is a redeploy of the previous image tag; the database migrations are additive. Requests that fail validation return HTTP 422 with the rule codes listed in the service.
