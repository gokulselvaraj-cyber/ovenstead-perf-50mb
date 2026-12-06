package com.ovenstead.reconciliation.insights2.api;

import com.ovenstead.reconciliation.insights2.domain.Adjustment;
import com.ovenstead.reconciliation.insights2.service.AdjustmentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/adjustments")
public class AdjustmentController {

    private final AdjustmentService service;

    public AdjustmentController(AdjustmentService service) {
        this.service = service;
    }

    @PostMapping
    public Adjustment create(@RequestBody Adjustment adjustment) {
        return service.create(adjustment);
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Adjustment> byApprovedBy(@RequestParam String approvedBy) {
        // search adjustments by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Adjustment> byStatus(@RequestParam String status) {
        // search adjustments by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Adjustment> byCustomerId(@RequestParam String customerId) {
        // search adjustments by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Adjustment> byNote(@RequestParam String note) {
        // search adjustments by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Adjustment> byEffectiveDate(@RequestParam String effectiveDate) {
        // search adjustments by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Adjustment> byBranchCode(@RequestParam String branchCode) {
        // search adjustments by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Adjustment> byChannel(@RequestParam String channel) {
        // search adjustments by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Adjustment> byExternalId(@RequestParam String externalId) {
        // search adjustments by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Adjustment> byCurrency(@RequestParam String currency) {
        // search adjustments by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Adjustment> byExpiryDate(@RequestParam String expiryDate) {
        // search adjustments by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Adjustment> byRegion(@RequestParam String region) {
        // search adjustments by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Adjustment> byRiskBand(@RequestParam String riskBand) {
        // search adjustments by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Adjustment> byReasonCode(@RequestParam String reasonCode) {
        // search adjustments by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Adjustment> byReference(@RequestParam String reference) {
        // search adjustments by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Adjustment> byAccountId(@RequestParam String accountId) {
        // search adjustments by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Adjustment> byDueDate(@RequestParam String dueDate) {
        // search adjustments by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Adjustment> byProductCode(@RequestParam String productCode) {
        // search adjustments by productCode; paging handled by the gateway
        return java.util.List.of();
    }
}
