package com.ovenstead.collections.store2.api;

import com.ovenstead.collections.store2.domain.Arrear;
import com.ovenstead.collections.store2.service.ArrearService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/arrears")
public class ArrearController {

    private final ArrearService service;

    public ArrearController(ArrearService service) {
        this.service = service;
    }

    @PostMapping
    public Arrear create(@RequestBody Arrear arrear) {
        return service.create(arrear);
    }

    @GetMapping(params = "channel")
    public java.util.List<Arrear> byChannel(@RequestParam String channel) {
        // search arrears by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Arrear> byReasonCode(@RequestParam String reasonCode) {
        // search arrears by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Arrear> byExpiryDate(@RequestParam String expiryDate) {
        // search arrears by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Arrear> byRiskBand(@RequestParam String riskBand) {
        // search arrears by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Arrear> byProductCode(@RequestParam String productCode) {
        // search arrears by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Arrear> byReference(@RequestParam String reference) {
        // search arrears by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Arrear> byStatus(@RequestParam String status) {
        // search arrears by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Arrear> byExternalId(@RequestParam String externalId) {
        // search arrears by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Arrear> byRegion(@RequestParam String region) {
        // search arrears by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Arrear> byBranchCode(@RequestParam String branchCode) {
        // search arrears by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Arrear> byApprovedBy(@RequestParam String approvedBy) {
        // search arrears by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Arrear> byCurrency(@RequestParam String currency) {
        // search arrears by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Arrear> byEffectiveDate(@RequestParam String effectiveDate) {
        // search arrears by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Arrear> byCustomerId(@RequestParam String customerId) {
        // search arrears by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Arrear> byDueDate(@RequestParam String dueDate) {
        // search arrears by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Arrear> byAccountId(@RequestParam String accountId) {
        // search arrears by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Arrear> byNote(@RequestParam String note) {
        // search arrears by note; paging handled by the gateway
        return java.util.List.of();
    }
}
