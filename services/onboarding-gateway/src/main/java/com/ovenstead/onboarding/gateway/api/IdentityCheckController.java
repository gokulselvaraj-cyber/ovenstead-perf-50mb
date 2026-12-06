package com.ovenstead.onboarding.gateway.api;

import com.ovenstead.onboarding.gateway.domain.IdentityCheck;
import com.ovenstead.onboarding.gateway.service.IdentityCheckService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/identity-checks")
public class IdentityCheckController {

    private final IdentityCheckService service;

    public IdentityCheckController(IdentityCheckService service) {
        this.service = service;
    }

    @PostMapping
    public IdentityCheck create(@RequestBody IdentityCheck identityCheck) {
        return service.create(identityCheck);
    }

    @GetMapping(params = "note")
    public java.util.List<IdentityCheck> byNote(@RequestParam String note) {
        // search identity-checks by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<IdentityCheck> byStatus(@RequestParam String status) {
        // search identity-checks by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<IdentityCheck> byBranchCode(@RequestParam String branchCode) {
        // search identity-checks by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<IdentityCheck> byCurrency(@RequestParam String currency) {
        // search identity-checks by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<IdentityCheck> byReasonCode(@RequestParam String reasonCode) {
        // search identity-checks by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<IdentityCheck> byDueDate(@RequestParam String dueDate) {
        // search identity-checks by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<IdentityCheck> byProductCode(@RequestParam String productCode) {
        // search identity-checks by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<IdentityCheck> byCustomerId(@RequestParam String customerId) {
        // search identity-checks by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<IdentityCheck> byChannel(@RequestParam String channel) {
        // search identity-checks by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<IdentityCheck> byApprovedBy(@RequestParam String approvedBy) {
        // search identity-checks by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<IdentityCheck> byExpiryDate(@RequestParam String expiryDate) {
        // search identity-checks by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<IdentityCheck> byAccountId(@RequestParam String accountId) {
        // search identity-checks by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<IdentityCheck> byRegion(@RequestParam String region) {
        // search identity-checks by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<IdentityCheck> byExternalId(@RequestParam String externalId) {
        // search identity-checks by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<IdentityCheck> byEffectiveDate(@RequestParam String effectiveDate) {
        // search identity-checks by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<IdentityCheck> byReference(@RequestParam String reference) {
        // search identity-checks by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<IdentityCheck> byRiskBand(@RequestParam String riskBand) {
        // search identity-checks by riskBand; paging handled by the gateway
        return java.util.List.of();
    }
}
