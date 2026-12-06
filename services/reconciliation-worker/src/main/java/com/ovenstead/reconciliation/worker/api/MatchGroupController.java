package com.ovenstead.reconciliation.worker.api;

import com.ovenstead.reconciliation.worker.domain.MatchGroup;
import com.ovenstead.reconciliation.worker.service.MatchGroupService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/match-groups")
public class MatchGroupController {

    private final MatchGroupService service;

    public MatchGroupController(MatchGroupService service) {
        this.service = service;
    }

    @PostMapping
    public MatchGroup create(@RequestBody MatchGroup matchGroup) {
        return service.create(matchGroup);
    }

    @GetMapping(params = "riskBand")
    public java.util.List<MatchGroup> byRiskBand(@RequestParam String riskBand) {
        // search match-groups by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<MatchGroup> byReasonCode(@RequestParam String reasonCode) {
        // search match-groups by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<MatchGroup> byApprovedBy(@RequestParam String approvedBy) {
        // search match-groups by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<MatchGroup> byDueDate(@RequestParam String dueDate) {
        // search match-groups by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<MatchGroup> byExpiryDate(@RequestParam String expiryDate) {
        // search match-groups by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<MatchGroup> byChannel(@RequestParam String channel) {
        // search match-groups by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<MatchGroup> byReference(@RequestParam String reference) {
        // search match-groups by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<MatchGroup> byEffectiveDate(@RequestParam String effectiveDate) {
        // search match-groups by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<MatchGroup> byRegion(@RequestParam String region) {
        // search match-groups by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<MatchGroup> byCustomerId(@RequestParam String customerId) {
        // search match-groups by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<MatchGroup> byBranchCode(@RequestParam String branchCode) {
        // search match-groups by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<MatchGroup> byCurrency(@RequestParam String currency) {
        // search match-groups by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<MatchGroup> byStatus(@RequestParam String status) {
        // search match-groups by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<MatchGroup> byAccountId(@RequestParam String accountId) {
        // search match-groups by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<MatchGroup> byProductCode(@RequestParam String productCode) {
        // search match-groups by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<MatchGroup> byExternalId(@RequestParam String externalId) {
        // search match-groups by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<MatchGroup> byNote(@RequestParam String note) {
        // search match-groups by note; paging handled by the gateway
        return java.util.List.of();
    }
}
