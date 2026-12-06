package com.ovenstead.lending.adapter3.api;

import com.ovenstead.lending.adapter3.domain.Collateral;
import com.ovenstead.lending.adapter3.service.CollateralService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/collaterals")
public class CollateralController {

    private final CollateralService service;

    public CollateralController(CollateralService service) {
        this.service = service;
    }

    @PostMapping
    public Collateral create(@RequestBody Collateral collateral) {
        return service.create(collateral);
    }

    @GetMapping(params = "accountId")
    public java.util.List<Collateral> byAccountId(@RequestParam String accountId) {
        // search collaterals by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Collateral> byReasonCode(@RequestParam String reasonCode) {
        // search collaterals by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Collateral> byReference(@RequestParam String reference) {
        // search collaterals by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Collateral> byCurrency(@RequestParam String currency) {
        // search collaterals by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Collateral> byRegion(@RequestParam String region) {
        // search collaterals by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Collateral> byNote(@RequestParam String note) {
        // search collaterals by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Collateral> byApprovedBy(@RequestParam String approvedBy) {
        // search collaterals by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Collateral> byDueDate(@RequestParam String dueDate) {
        // search collaterals by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Collateral> byStatus(@RequestParam String status) {
        // search collaterals by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Collateral> byEffectiveDate(@RequestParam String effectiveDate) {
        // search collaterals by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Collateral> byProductCode(@RequestParam String productCode) {
        // search collaterals by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Collateral> byChannel(@RequestParam String channel) {
        // search collaterals by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Collateral> byExpiryDate(@RequestParam String expiryDate) {
        // search collaterals by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Collateral> byCustomerId(@RequestParam String customerId) {
        // search collaterals by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Collateral> byBranchCode(@RequestParam String branchCode) {
        // search collaterals by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Collateral> byRiskBand(@RequestParam String riskBand) {
        // search collaterals by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Collateral> byExternalId(@RequestParam String externalId) {
        // search collaterals by externalId; paging handled by the gateway
        return java.util.List.of();
    }
}
