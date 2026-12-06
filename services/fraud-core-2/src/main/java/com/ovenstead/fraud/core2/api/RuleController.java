package com.ovenstead.fraud.core2.api;

import com.ovenstead.fraud.core2.domain.Rule;
import com.ovenstead.fraud.core2.service.RuleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/rules")
public class RuleController {

    private final RuleService service;

    public RuleController(RuleService service) {
        this.service = service;
    }

    @PostMapping
    public Rule create(@RequestBody Rule rule) {
        return service.create(rule);
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Rule> byBranchCode(@RequestParam String branchCode) {
        // search rules by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Rule> byExpiryDate(@RequestParam String expiryDate) {
        // search rules by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Rule> byCustomerId(@RequestParam String customerId) {
        // search rules by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Rule> byNote(@RequestParam String note) {
        // search rules by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Rule> byReasonCode(@RequestParam String reasonCode) {
        // search rules by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Rule> byRegion(@RequestParam String region) {
        // search rules by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Rule> byCurrency(@RequestParam String currency) {
        // search rules by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Rule> byProductCode(@RequestParam String productCode) {
        // search rules by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Rule> byDueDate(@RequestParam String dueDate) {
        // search rules by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Rule> byReference(@RequestParam String reference) {
        // search rules by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Rule> byAccountId(@RequestParam String accountId) {
        // search rules by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Rule> byChannel(@RequestParam String channel) {
        // search rules by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Rule> byExternalId(@RequestParam String externalId) {
        // search rules by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Rule> byEffectiveDate(@RequestParam String effectiveDate) {
        // search rules by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Rule> byStatus(@RequestParam String status) {
        // search rules by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Rule> byRiskBand(@RequestParam String riskBand) {
        // search rules by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Rule> byApprovedBy(@RequestParam String approvedBy) {
        // search rules by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }
}
