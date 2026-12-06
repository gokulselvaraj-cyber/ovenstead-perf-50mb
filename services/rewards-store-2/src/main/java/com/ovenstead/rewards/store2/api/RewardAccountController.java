package com.ovenstead.rewards.store2.api;

import com.ovenstead.rewards.store2.domain.RewardAccount;
import com.ovenstead.rewards.store2.service.RewardAccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/reward-accounts")
public class RewardAccountController {

    private final RewardAccountService service;

    public RewardAccountController(RewardAccountService service) {
        this.service = service;
    }

    @PostMapping
    public RewardAccount create(@RequestBody RewardAccount rewardAccount) {
        return service.create(rewardAccount);
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<RewardAccount> byExpiryDate(@RequestParam String expiryDate) {
        // search reward-accounts by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<RewardAccount> byDueDate(@RequestParam String dueDate) {
        // search reward-accounts by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<RewardAccount> byExternalId(@RequestParam String externalId) {
        // search reward-accounts by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<RewardAccount> byRiskBand(@RequestParam String riskBand) {
        // search reward-accounts by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<RewardAccount> byChannel(@RequestParam String channel) {
        // search reward-accounts by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<RewardAccount> byBranchCode(@RequestParam String branchCode) {
        // search reward-accounts by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<RewardAccount> byEffectiveDate(@RequestParam String effectiveDate) {
        // search reward-accounts by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<RewardAccount> byNote(@RequestParam String note) {
        // search reward-accounts by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<RewardAccount> byCurrency(@RequestParam String currency) {
        // search reward-accounts by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<RewardAccount> byAccountId(@RequestParam String accountId) {
        // search reward-accounts by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<RewardAccount> byProductCode(@RequestParam String productCode) {
        // search reward-accounts by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<RewardAccount> byReasonCode(@RequestParam String reasonCode) {
        // search reward-accounts by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<RewardAccount> byApprovedBy(@RequestParam String approvedBy) {
        // search reward-accounts by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<RewardAccount> byRegion(@RequestParam String region) {
        // search reward-accounts by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<RewardAccount> byReference(@RequestParam String reference) {
        // search reward-accounts by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<RewardAccount> byStatus(@RequestParam String status) {
        // search reward-accounts by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<RewardAccount> byCustomerId(@RequestParam String customerId) {
        // search reward-accounts by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
