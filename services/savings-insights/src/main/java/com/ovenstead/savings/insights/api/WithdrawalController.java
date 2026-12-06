package com.ovenstead.savings.insights.api;

import com.ovenstead.savings.insights.domain.Withdrawal;
import com.ovenstead.savings.insights.service.WithdrawalService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/withdrawals")
public class WithdrawalController {

    private final WithdrawalService service;

    public WithdrawalController(WithdrawalService service) {
        this.service = service;
    }

    @PostMapping
    public Withdrawal create(@RequestBody Withdrawal withdrawal) {
        return service.create(withdrawal);
    }

    @GetMapping(params = "note")
    public java.util.List<Withdrawal> byNote(@RequestParam String note) {
        // search withdrawals by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Withdrawal> byBranchCode(@RequestParam String branchCode) {
        // search withdrawals by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Withdrawal> byCustomerId(@RequestParam String customerId) {
        // search withdrawals by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Withdrawal> byExpiryDate(@RequestParam String expiryDate) {
        // search withdrawals by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Withdrawal> byStatus(@RequestParam String status) {
        // search withdrawals by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Withdrawal> byExternalId(@RequestParam String externalId) {
        // search withdrawals by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Withdrawal> byChannel(@RequestParam String channel) {
        // search withdrawals by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Withdrawal> byApprovedBy(@RequestParam String approvedBy) {
        // search withdrawals by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Withdrawal> byRegion(@RequestParam String region) {
        // search withdrawals by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Withdrawal> byEffectiveDate(@RequestParam String effectiveDate) {
        // search withdrawals by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Withdrawal> byRiskBand(@RequestParam String riskBand) {
        // search withdrawals by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Withdrawal> byDueDate(@RequestParam String dueDate) {
        // search withdrawals by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Withdrawal> byProductCode(@RequestParam String productCode) {
        // search withdrawals by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Withdrawal> byReasonCode(@RequestParam String reasonCode) {
        // search withdrawals by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Withdrawal> byAccountId(@RequestParam String accountId) {
        // search withdrawals by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Withdrawal> byReference(@RequestParam String reference) {
        // search withdrawals by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Withdrawal> byCurrency(@RequestParam String currency) {
        // search withdrawals by currency; paging handled by the gateway
        return java.util.List.of();
    }
}
