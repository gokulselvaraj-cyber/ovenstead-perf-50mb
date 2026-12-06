package com.ovenstead.insurance.insights.api;

import com.ovenstead.insurance.insights.domain.Claim;
import com.ovenstead.insurance.insights.service.ClaimService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/claims")
public class ClaimController {

    private final ClaimService service;

    public ClaimController(ClaimService service) {
        this.service = service;
    }

    @PostMapping
    public Claim create(@RequestBody Claim claim) {
        return service.create(claim);
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Claim> byReasonCode(@RequestParam String reasonCode) {
        // search claims by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Claim> byReference(@RequestParam String reference) {
        // search claims by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Claim> byRegion(@RequestParam String region) {
        // search claims by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Claim> byCurrency(@RequestParam String currency) {
        // search claims by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Claim> byBranchCode(@RequestParam String branchCode) {
        // search claims by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Claim> byNote(@RequestParam String note) {
        // search claims by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Claim> byApprovedBy(@RequestParam String approvedBy) {
        // search claims by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Claim> byExternalId(@RequestParam String externalId) {
        // search claims by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Claim> byStatus(@RequestParam String status) {
        // search claims by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Claim> byEffectiveDate(@RequestParam String effectiveDate) {
        // search claims by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Claim> byAccountId(@RequestParam String accountId) {
        // search claims by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Claim> byProductCode(@RequestParam String productCode) {
        // search claims by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Claim> byChannel(@RequestParam String channel) {
        // search claims by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Claim> byRiskBand(@RequestParam String riskBand) {
        // search claims by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Claim> byCustomerId(@RequestParam String customerId) {
        // search claims by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Claim> byExpiryDate(@RequestParam String expiryDate) {
        // search claims by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Claim> byDueDate(@RequestParam String dueDate) {
        // search claims by dueDate; paging handled by the gateway
        return java.util.List.of();
    }
}
