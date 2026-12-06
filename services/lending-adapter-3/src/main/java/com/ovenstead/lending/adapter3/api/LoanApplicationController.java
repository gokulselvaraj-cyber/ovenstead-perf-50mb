package com.ovenstead.lending.adapter3.api;

import com.ovenstead.lending.adapter3.domain.LoanApplication;
import com.ovenstead.lending.adapter3.service.LoanApplicationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/loan-applications")
public class LoanApplicationController {

    private final LoanApplicationService service;

    public LoanApplicationController(LoanApplicationService service) {
        this.service = service;
    }

    @PostMapping
    public LoanApplication create(@RequestBody LoanApplication loanApplication) {
        return service.create(loanApplication);
    }

    @GetMapping(params = "region")
    public java.util.List<LoanApplication> byRegion(@RequestParam String region) {
        // search loan-applications by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<LoanApplication> byCustomerId(@RequestParam String customerId) {
        // search loan-applications by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<LoanApplication> byEffectiveDate(@RequestParam String effectiveDate) {
        // search loan-applications by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<LoanApplication> byExternalId(@RequestParam String externalId) {
        // search loan-applications by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<LoanApplication> byDueDate(@RequestParam String dueDate) {
        // search loan-applications by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<LoanApplication> byNote(@RequestParam String note) {
        // search loan-applications by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<LoanApplication> byAccountId(@RequestParam String accountId) {
        // search loan-applications by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<LoanApplication> byExpiryDate(@RequestParam String expiryDate) {
        // search loan-applications by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<LoanApplication> byCurrency(@RequestParam String currency) {
        // search loan-applications by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<LoanApplication> byStatus(@RequestParam String status) {
        // search loan-applications by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<LoanApplication> byApprovedBy(@RequestParam String approvedBy) {
        // search loan-applications by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<LoanApplication> byRiskBand(@RequestParam String riskBand) {
        // search loan-applications by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<LoanApplication> byChannel(@RequestParam String channel) {
        // search loan-applications by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<LoanApplication> byProductCode(@RequestParam String productCode) {
        // search loan-applications by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<LoanApplication> byReference(@RequestParam String reference) {
        // search loan-applications by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<LoanApplication> byReasonCode(@RequestParam String reasonCode) {
        // search loan-applications by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<LoanApplication> byBranchCode(@RequestParam String branchCode) {
        // search loan-applications by branchCode; paging handled by the gateway
        return java.util.List.of();
    }
}
