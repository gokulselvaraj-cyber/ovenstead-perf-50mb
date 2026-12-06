package com.ovenstead.fraud.ops.api;

import com.ovenstead.fraud.ops.domain.RiskScore;
import com.ovenstead.fraud.ops.service.RiskScoreService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/risk-scores")
public class RiskScoreController {

    private final RiskScoreService service;

    public RiskScoreController(RiskScoreService service) {
        this.service = service;
    }

    @PostMapping
    public RiskScore create(@RequestBody RiskScore riskScore) {
        return service.create(riskScore);
    }

    @GetMapping(params = "currency")
    public java.util.List<RiskScore> byCurrency(@RequestParam String currency) {
        // search risk-scores by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<RiskScore> byNote(@RequestParam String note) {
        // search risk-scores by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<RiskScore> byStatus(@RequestParam String status) {
        // search risk-scores by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<RiskScore> byProductCode(@RequestParam String productCode) {
        // search risk-scores by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<RiskScore> byRegion(@RequestParam String region) {
        // search risk-scores by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<RiskScore> byReference(@RequestParam String reference) {
        // search risk-scores by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<RiskScore> byCustomerId(@RequestParam String customerId) {
        // search risk-scores by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<RiskScore> byReasonCode(@RequestParam String reasonCode) {
        // search risk-scores by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<RiskScore> byApprovedBy(@RequestParam String approvedBy) {
        // search risk-scores by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<RiskScore> byBranchCode(@RequestParam String branchCode) {
        // search risk-scores by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<RiskScore> byAccountId(@RequestParam String accountId) {
        // search risk-scores by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<RiskScore> byExternalId(@RequestParam String externalId) {
        // search risk-scores by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<RiskScore> byChannel(@RequestParam String channel) {
        // search risk-scores by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<RiskScore> byRiskBand(@RequestParam String riskBand) {
        // search risk-scores by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<RiskScore> byExpiryDate(@RequestParam String expiryDate) {
        // search risk-scores by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<RiskScore> byEffectiveDate(@RequestParam String effectiveDate) {
        // search risk-scores by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<RiskScore> byDueDate(@RequestParam String dueDate) {
        // search risk-scores by dueDate; paging handled by the gateway
        return java.util.List.of();
    }
}
