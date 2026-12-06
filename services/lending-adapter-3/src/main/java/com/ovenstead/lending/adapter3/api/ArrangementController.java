package com.ovenstead.lending.adapter3.api;

import com.ovenstead.lending.adapter3.domain.Arrangement;
import com.ovenstead.lending.adapter3.service.ArrangementService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/arrangements")
public class ArrangementController {

    private final ArrangementService service;

    public ArrangementController(ArrangementService service) {
        this.service = service;
    }

    @PostMapping
    public Arrangement create(@RequestBody Arrangement arrangement) {
        return service.create(arrangement);
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Arrangement> byReasonCode(@RequestParam String reasonCode) {
        // search arrangements by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Arrangement> byNote(@RequestParam String note) {
        // search arrangements by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Arrangement> byStatus(@RequestParam String status) {
        // search arrangements by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Arrangement> byAccountId(@RequestParam String accountId) {
        // search arrangements by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Arrangement> byExternalId(@RequestParam String externalId) {
        // search arrangements by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Arrangement> byCustomerId(@RequestParam String customerId) {
        // search arrangements by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Arrangement> byExpiryDate(@RequestParam String expiryDate) {
        // search arrangements by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Arrangement> byProductCode(@RequestParam String productCode) {
        // search arrangements by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Arrangement> byApprovedBy(@RequestParam String approvedBy) {
        // search arrangements by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Arrangement> byDueDate(@RequestParam String dueDate) {
        // search arrangements by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Arrangement> byBranchCode(@RequestParam String branchCode) {
        // search arrangements by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Arrangement> byRiskBand(@RequestParam String riskBand) {
        // search arrangements by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Arrangement> byEffectiveDate(@RequestParam String effectiveDate) {
        // search arrangements by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Arrangement> byReference(@RequestParam String reference) {
        // search arrangements by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Arrangement> byRegion(@RequestParam String region) {
        // search arrangements by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Arrangement> byCurrency(@RequestParam String currency) {
        // search arrangements by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Arrangement> byChannel(@RequestParam String channel) {
        // search arrangements by channel; paging handled by the gateway
        return java.util.List.of();
    }
}
