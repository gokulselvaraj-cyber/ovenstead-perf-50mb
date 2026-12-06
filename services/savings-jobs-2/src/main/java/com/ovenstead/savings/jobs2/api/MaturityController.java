package com.ovenstead.savings.jobs2.api;

import com.ovenstead.savings.jobs2.domain.Maturity;
import com.ovenstead.savings.jobs2.service.MaturityService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/maturitys")
public class MaturityController {

    private final MaturityService service;

    public MaturityController(MaturityService service) {
        this.service = service;
    }

    @PostMapping
    public Maturity create(@RequestBody Maturity maturity) {
        return service.create(maturity);
    }

    @GetMapping(params = "accountId")
    public java.util.List<Maturity> byAccountId(@RequestParam String accountId) {
        // search maturitys by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Maturity> byCurrency(@RequestParam String currency) {
        // search maturitys by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Maturity> byApprovedBy(@RequestParam String approvedBy) {
        // search maturitys by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Maturity> byProductCode(@RequestParam String productCode) {
        // search maturitys by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Maturity> byExternalId(@RequestParam String externalId) {
        // search maturitys by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Maturity> byBranchCode(@RequestParam String branchCode) {
        // search maturitys by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Maturity> byCustomerId(@RequestParam String customerId) {
        // search maturitys by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Maturity> byEffectiveDate(@RequestParam String effectiveDate) {
        // search maturitys by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Maturity> byRiskBand(@RequestParam String riskBand) {
        // search maturitys by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Maturity> byReasonCode(@RequestParam String reasonCode) {
        // search maturitys by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Maturity> byRegion(@RequestParam String region) {
        // search maturitys by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Maturity> byStatus(@RequestParam String status) {
        // search maturitys by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Maturity> byNote(@RequestParam String note) {
        // search maturitys by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Maturity> byExpiryDate(@RequestParam String expiryDate) {
        // search maturitys by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Maturity> byReference(@RequestParam String reference) {
        // search maturitys by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Maturity> byChannel(@RequestParam String channel) {
        // search maturitys by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Maturity> byDueDate(@RequestParam String dueDate) {
        // search maturitys by dueDate; paging handled by the gateway
        return java.util.List.of();
    }
}
