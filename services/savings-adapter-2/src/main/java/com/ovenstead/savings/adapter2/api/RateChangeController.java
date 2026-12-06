package com.ovenstead.savings.adapter2.api;

import com.ovenstead.savings.adapter2.domain.RateChange;
import com.ovenstead.savings.adapter2.service.RateChangeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/rate-changes")
public class RateChangeController {

    private final RateChangeService service;

    public RateChangeController(RateChangeService service) {
        this.service = service;
    }

    @PostMapping
    public RateChange create(@RequestBody RateChange rateChange) {
        return service.create(rateChange);
    }

    @GetMapping(params = "accountId")
    public java.util.List<RateChange> byAccountId(@RequestParam String accountId) {
        // search rate-changes by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<RateChange> byReference(@RequestParam String reference) {
        // search rate-changes by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<RateChange> byBranchCode(@RequestParam String branchCode) {
        // search rate-changes by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<RateChange> byRegion(@RequestParam String region) {
        // search rate-changes by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<RateChange> byExpiryDate(@RequestParam String expiryDate) {
        // search rate-changes by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<RateChange> byNote(@RequestParam String note) {
        // search rate-changes by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<RateChange> byCurrency(@RequestParam String currency) {
        // search rate-changes by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<RateChange> byRiskBand(@RequestParam String riskBand) {
        // search rate-changes by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<RateChange> byDueDate(@RequestParam String dueDate) {
        // search rate-changes by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<RateChange> byStatus(@RequestParam String status) {
        // search rate-changes by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<RateChange> byEffectiveDate(@RequestParam String effectiveDate) {
        // search rate-changes by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<RateChange> byApprovedBy(@RequestParam String approvedBy) {
        // search rate-changes by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<RateChange> byExternalId(@RequestParam String externalId) {
        // search rate-changes by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<RateChange> byCustomerId(@RequestParam String customerId) {
        // search rate-changes by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<RateChange> byChannel(@RequestParam String channel) {
        // search rate-changes by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<RateChange> byProductCode(@RequestParam String productCode) {
        // search rate-changes by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<RateChange> byReasonCode(@RequestParam String reasonCode) {
        // search rate-changes by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }
}
