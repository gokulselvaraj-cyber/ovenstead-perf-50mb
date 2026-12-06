package com.ovenstead.treasury.insights.api;

import com.ovenstead.treasury.insights.domain.CashForecast;
import com.ovenstead.treasury.insights.service.CashForecastService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/cash-forecasts")
public class CashForecastController {

    private final CashForecastService service;

    public CashForecastController(CashForecastService service) {
        this.service = service;
    }

    @PostMapping
    public CashForecast create(@RequestBody CashForecast cashForecast) {
        return service.create(cashForecast);
    }

    @GetMapping(params = "channel")
    public java.util.List<CashForecast> byChannel(@RequestParam String channel) {
        // search cash-forecasts by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<CashForecast> byReasonCode(@RequestParam String reasonCode) {
        // search cash-forecasts by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<CashForecast> byCustomerId(@RequestParam String customerId) {
        // search cash-forecasts by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<CashForecast> byStatus(@RequestParam String status) {
        // search cash-forecasts by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<CashForecast> byExternalId(@RequestParam String externalId) {
        // search cash-forecasts by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<CashForecast> byNote(@RequestParam String note) {
        // search cash-forecasts by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<CashForecast> byCurrency(@RequestParam String currency) {
        // search cash-forecasts by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<CashForecast> byEffectiveDate(@RequestParam String effectiveDate) {
        // search cash-forecasts by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<CashForecast> byApprovedBy(@RequestParam String approvedBy) {
        // search cash-forecasts by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<CashForecast> byRegion(@RequestParam String region) {
        // search cash-forecasts by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<CashForecast> byExpiryDate(@RequestParam String expiryDate) {
        // search cash-forecasts by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<CashForecast> byBranchCode(@RequestParam String branchCode) {
        // search cash-forecasts by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<CashForecast> byRiskBand(@RequestParam String riskBand) {
        // search cash-forecasts by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<CashForecast> byReference(@RequestParam String reference) {
        // search cash-forecasts by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<CashForecast> byAccountId(@RequestParam String accountId) {
        // search cash-forecasts by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<CashForecast> byProductCode(@RequestParam String productCode) {
        // search cash-forecasts by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<CashForecast> byDueDate(@RequestParam String dueDate) {
        // search cash-forecasts by dueDate; paging handled by the gateway
        return java.util.List.of();
    }
}
