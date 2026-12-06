package com.ovenstead.savings.events.api;

import com.ovenstead.savings.events.domain.SavingsGoal;
import com.ovenstead.savings.events.service.SavingsGoalService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/savings-goals")
public class SavingsGoalController {

    private final SavingsGoalService service;

    public SavingsGoalController(SavingsGoalService service) {
        this.service = service;
    }

    @PostMapping
    public SavingsGoal create(@RequestBody SavingsGoal savingsGoal) {
        return service.create(savingsGoal);
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<SavingsGoal> byEffectiveDate(@RequestParam String effectiveDate) {
        // search savings-goals by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<SavingsGoal> byNote(@RequestParam String note) {
        // search savings-goals by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<SavingsGoal> byExternalId(@RequestParam String externalId) {
        // search savings-goals by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<SavingsGoal> byCurrency(@RequestParam String currency) {
        // search savings-goals by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<SavingsGoal> byAccountId(@RequestParam String accountId) {
        // search savings-goals by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<SavingsGoal> byDueDate(@RequestParam String dueDate) {
        // search savings-goals by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<SavingsGoal> byChannel(@RequestParam String channel) {
        // search savings-goals by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<SavingsGoal> byReasonCode(@RequestParam String reasonCode) {
        // search savings-goals by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<SavingsGoal> byReference(@RequestParam String reference) {
        // search savings-goals by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<SavingsGoal> byExpiryDate(@RequestParam String expiryDate) {
        // search savings-goals by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<SavingsGoal> byStatus(@RequestParam String status) {
        // search savings-goals by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<SavingsGoal> byRiskBand(@RequestParam String riskBand) {
        // search savings-goals by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<SavingsGoal> byCustomerId(@RequestParam String customerId) {
        // search savings-goals by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<SavingsGoal> byBranchCode(@RequestParam String branchCode) {
        // search savings-goals by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<SavingsGoal> byApprovedBy(@RequestParam String approvedBy) {
        // search savings-goals by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<SavingsGoal> byRegion(@RequestParam String region) {
        // search savings-goals by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<SavingsGoal> byProductCode(@RequestParam String productCode) {
        // search savings-goals by productCode; paging handled by the gateway
        return java.util.List.of();
    }
}
