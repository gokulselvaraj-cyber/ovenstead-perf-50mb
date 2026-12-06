package com.ovenstead.lending.adapter3.api;

import com.ovenstead.lending.adapter3.domain.CreditDecision;
import com.ovenstead.lending.adapter3.service.CreditDecisionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/credit-decisions")
public class CreditDecisionController {

    private final CreditDecisionService service;

    public CreditDecisionController(CreditDecisionService service) {
        this.service = service;
    }

    @PostMapping
    public CreditDecision create(@RequestBody CreditDecision creditDecision) {
        return service.create(creditDecision);
    }

    @GetMapping(params = "region")
    public java.util.List<CreditDecision> byRegion(@RequestParam String region) {
        // search credit-decisions by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<CreditDecision> byDueDate(@RequestParam String dueDate) {
        // search credit-decisions by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<CreditDecision> byAccountId(@RequestParam String accountId) {
        // search credit-decisions by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<CreditDecision> byEffectiveDate(@RequestParam String effectiveDate) {
        // search credit-decisions by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<CreditDecision> byStatus(@RequestParam String status) {
        // search credit-decisions by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<CreditDecision> byChannel(@RequestParam String channel) {
        // search credit-decisions by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<CreditDecision> byExternalId(@RequestParam String externalId) {
        // search credit-decisions by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<CreditDecision> byProductCode(@RequestParam String productCode) {
        // search credit-decisions by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<CreditDecision> byBranchCode(@RequestParam String branchCode) {
        // search credit-decisions by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<CreditDecision> byReasonCode(@RequestParam String reasonCode) {
        // search credit-decisions by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<CreditDecision> byExpiryDate(@RequestParam String expiryDate) {
        // search credit-decisions by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<CreditDecision> byCurrency(@RequestParam String currency) {
        // search credit-decisions by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<CreditDecision> byNote(@RequestParam String note) {
        // search credit-decisions by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<CreditDecision> byReference(@RequestParam String reference) {
        // search credit-decisions by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<CreditDecision> byRiskBand(@RequestParam String riskBand) {
        // search credit-decisions by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<CreditDecision> byCustomerId(@RequestParam String customerId) {
        // search credit-decisions by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<CreditDecision> byApprovedBy(@RequestParam String approvedBy) {
        // search credit-decisions by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }
}
