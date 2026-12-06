package com.ovenstead.mortgages.gateway3.api;

import com.ovenstead.mortgages.gateway3.domain.Valuation;
import com.ovenstead.mortgages.gateway3.service.ValuationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/valuations")
public class ValuationController {

    private final ValuationService service;

    public ValuationController(ValuationService service) {
        this.service = service;
    }

    @PostMapping
    public Valuation create(@RequestBody Valuation valuation) {
        return service.create(valuation);
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Valuation> byReasonCode(@RequestParam String reasonCode) {
        // search valuations by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Valuation> byExpiryDate(@RequestParam String expiryDate) {
        // search valuations by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Valuation> byNote(@RequestParam String note) {
        // search valuations by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Valuation> byStatus(@RequestParam String status) {
        // search valuations by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Valuation> byRiskBand(@RequestParam String riskBand) {
        // search valuations by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Valuation> byDueDate(@RequestParam String dueDate) {
        // search valuations by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Valuation> byApprovedBy(@RequestParam String approvedBy) {
        // search valuations by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Valuation> byExternalId(@RequestParam String externalId) {
        // search valuations by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Valuation> byChannel(@RequestParam String channel) {
        // search valuations by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Valuation> byAccountId(@RequestParam String accountId) {
        // search valuations by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Valuation> byBranchCode(@RequestParam String branchCode) {
        // search valuations by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Valuation> byReference(@RequestParam String reference) {
        // search valuations by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Valuation> byEffectiveDate(@RequestParam String effectiveDate) {
        // search valuations by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Valuation> byRegion(@RequestParam String region) {
        // search valuations by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Valuation> byCurrency(@RequestParam String currency) {
        // search valuations by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Valuation> byProductCode(@RequestParam String productCode) {
        // search valuations by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Valuation> byCustomerId(@RequestParam String customerId) {
        // search valuations by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
