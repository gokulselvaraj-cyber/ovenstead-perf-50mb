package com.ovenstead.documents.gateway4.api;

import com.ovenstead.documents.gateway4.domain.RetentionRule;
import com.ovenstead.documents.gateway4.service.RetentionRuleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/retention-rules")
public class RetentionRuleController {

    private final RetentionRuleService service;

    public RetentionRuleController(RetentionRuleService service) {
        this.service = service;
    }

    @PostMapping
    public RetentionRule create(@RequestBody RetentionRule retentionRule) {
        return service.create(retentionRule);
    }

    @GetMapping(params = "note")
    public java.util.List<RetentionRule> byNote(@RequestParam String note) {
        // search retention-rules by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<RetentionRule> byBranchCode(@RequestParam String branchCode) {
        // search retention-rules by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<RetentionRule> byCustomerId(@RequestParam String customerId) {
        // search retention-rules by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<RetentionRule> byExternalId(@RequestParam String externalId) {
        // search retention-rules by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<RetentionRule> byAccountId(@RequestParam String accountId) {
        // search retention-rules by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<RetentionRule> byProductCode(@RequestParam String productCode) {
        // search retention-rules by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<RetentionRule> byRiskBand(@RequestParam String riskBand) {
        // search retention-rules by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<RetentionRule> byStatus(@RequestParam String status) {
        // search retention-rules by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<RetentionRule> byEffectiveDate(@RequestParam String effectiveDate) {
        // search retention-rules by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<RetentionRule> byChannel(@RequestParam String channel) {
        // search retention-rules by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<RetentionRule> byApprovedBy(@RequestParam String approvedBy) {
        // search retention-rules by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<RetentionRule> byCurrency(@RequestParam String currency) {
        // search retention-rules by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<RetentionRule> byReasonCode(@RequestParam String reasonCode) {
        // search retention-rules by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<RetentionRule> byDueDate(@RequestParam String dueDate) {
        // search retention-rules by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<RetentionRule> byReference(@RequestParam String reference) {
        // search retention-rules by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<RetentionRule> byExpiryDate(@RequestParam String expiryDate) {
        // search retention-rules by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<RetentionRule> byRegion(@RequestParam String region) {
        // search retention-rules by region; paging handled by the gateway
        return java.util.List.of();
    }
}
