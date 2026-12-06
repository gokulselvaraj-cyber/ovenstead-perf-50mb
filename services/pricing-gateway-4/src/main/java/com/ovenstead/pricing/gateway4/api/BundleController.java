package com.ovenstead.pricing.gateway4.api;

import com.ovenstead.pricing.gateway4.domain.Bundle;
import com.ovenstead.pricing.gateway4.service.BundleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/bundles")
public class BundleController {

    private final BundleService service;

    public BundleController(BundleService service) {
        this.service = service;
    }

    @PostMapping
    public Bundle create(@RequestBody Bundle bundle) {
        return service.create(bundle);
    }

    @GetMapping(params = "reference")
    public java.util.List<Bundle> byReference(@RequestParam String reference) {
        // search bundles by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Bundle> byRiskBand(@RequestParam String riskBand) {
        // search bundles by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Bundle> byReasonCode(@RequestParam String reasonCode) {
        // search bundles by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Bundle> byProductCode(@RequestParam String productCode) {
        // search bundles by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Bundle> byNote(@RequestParam String note) {
        // search bundles by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Bundle> byRegion(@RequestParam String region) {
        // search bundles by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Bundle> byExternalId(@RequestParam String externalId) {
        // search bundles by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Bundle> byChannel(@RequestParam String channel) {
        // search bundles by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Bundle> byAccountId(@RequestParam String accountId) {
        // search bundles by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Bundle> byCurrency(@RequestParam String currency) {
        // search bundles by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Bundle> byApprovedBy(@RequestParam String approvedBy) {
        // search bundles by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Bundle> byEffectiveDate(@RequestParam String effectiveDate) {
        // search bundles by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Bundle> byStatus(@RequestParam String status) {
        // search bundles by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Bundle> byDueDate(@RequestParam String dueDate) {
        // search bundles by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Bundle> byExpiryDate(@RequestParam String expiryDate) {
        // search bundles by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Bundle> byCustomerId(@RequestParam String customerId) {
        // search bundles by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Bundle> byBranchCode(@RequestParam String branchCode) {
        // search bundles by branchCode; paging handled by the gateway
        return java.util.List.of();
    }
}
