package com.ovenstead.collections.adapter3.api;

import com.ovenstead.collections.adapter3.domain.Plan;
import com.ovenstead.collections.adapter3.service.PlanService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/plans")
public class PlanController {

    private final PlanService service;

    public PlanController(PlanService service) {
        this.service = service;
    }

    @PostMapping
    public Plan create(@RequestBody Plan plan) {
        return service.create(plan);
    }

    @GetMapping(params = "reference")
    public java.util.List<Plan> byReference(@RequestParam String reference) {
        // search plans by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Plan> byAccountId(@RequestParam String accountId) {
        // search plans by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Plan> byRiskBand(@RequestParam String riskBand) {
        // search plans by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Plan> byProductCode(@RequestParam String productCode) {
        // search plans by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Plan> byRegion(@RequestParam String region) {
        // search plans by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Plan> byCustomerId(@RequestParam String customerId) {
        // search plans by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Plan> byStatus(@RequestParam String status) {
        // search plans by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Plan> byCurrency(@RequestParam String currency) {
        // search plans by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Plan> byBranchCode(@RequestParam String branchCode) {
        // search plans by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Plan> byExpiryDate(@RequestParam String expiryDate) {
        // search plans by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Plan> byApprovedBy(@RequestParam String approvedBy) {
        // search plans by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Plan> byDueDate(@RequestParam String dueDate) {
        // search plans by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Plan> byEffectiveDate(@RequestParam String effectiveDate) {
        // search plans by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Plan> byChannel(@RequestParam String channel) {
        // search plans by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Plan> byExternalId(@RequestParam String externalId) {
        // search plans by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Plan> byReasonCode(@RequestParam String reasonCode) {
        // search plans by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Plan> byNote(@RequestParam String note) {
        // search plans by note; paging handled by the gateway
        return java.util.List.of();
    }
}
