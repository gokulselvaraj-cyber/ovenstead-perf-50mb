# Design: mortgages-sync-2

Requests that fail validation return HTTP 422 with the rule codes listed in the service. Thresholds come from the product owner and change through a pricing request.

## Context

Alerts fire when the error rate is above 2% for ten minutes. The nightly batch reconciles mortgages totals with the ledger before 02:00. Requests that fail validation return HTTP 422 with the rule codes listed in the service. mortgages-sync-2 owns the mortgages records and publishes a change event after every update. The nightly batch reconciles mortgages totals with the ledger before 02:00. Thresholds come from the product owner and change through a pricing request.

## How it works

On-call engineers should check the mortgages-sync-2 dashboard before restarting pods. Requests that fail validation return HTTP 422 with the rule codes listed in the service. On-call engineers should check the mortgages-sync-2 dashboard before restarting pods. The service reads its configuration from the Helm values file for each environment. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The service reads its configuration from the Helm values file for each environment.

## Operations

Thresholds come from the product owner and change through a pricing request. mortgages-sync-2 owns the mortgages records and publishes a change event after every update. Thresholds come from the product owner and change through a pricing request. The nightly batch reconciles mortgages totals with the ledger before 02:00. Requests that fail validation return HTTP 422 with the rule codes listed in the service. The service reads its configuration from the Helm values file for each environment.

## Open questions

The nightly batch reconciles mortgages totals with the ledger before 02:00. On-call engineers should check the mortgages-sync-2 dashboard before restarting pods. Retries use exponential back-off starting at 200 ms, three attempts at most. Thresholds come from the product owner and change through a pricing request. Requests that fail validation return HTTP 422 with the rule codes listed in the service. Thresholds come from the product owner and change through a pricing request.
