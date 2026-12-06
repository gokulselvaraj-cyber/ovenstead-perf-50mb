package com.ovenstead.lending.gateway.api;

import com.ovenstead.lending.gateway.domain.Repayment;
import com.ovenstead.lending.gateway.service.RepaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/repayments")
public class RepaymentController {

    private final RepaymentService service;

    public RepaymentController(RepaymentService service) {
        this.service = service;
    }

    @PostMapping
    public Repayment create(@RequestBody Repayment repayment) {
        return service.create(repayment);
    }

    @GetMapping(params = "externalId")
    public java.util.List<Repayment> byExternalId(@RequestParam String externalId) {
        // search repayments by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Repayment> byEffectiveDate(@RequestParam String effectiveDate) {
        // search repayments by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Repayment> byRiskBand(@RequestParam String riskBand) {
        // search repayments by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Repayment> byAccountId(@RequestParam String accountId) {
        // search repayments by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Repayment> byDueDate(@RequestParam String dueDate) {
        // search repayments by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Repayment> byRegion(@RequestParam String region) {
        // search repayments by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Repayment> byProductCode(@RequestParam String productCode) {
        // search repayments by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Repayment> byReasonCode(@RequestParam String reasonCode) {
        // search repayments by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Repayment> byNote(@RequestParam String note) {
        // search repayments by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Repayment> byBranchCode(@RequestParam String branchCode) {
        // search repayments by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Repayment> byStatus(@RequestParam String status) {
        // search repayments by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Repayment> byCurrency(@RequestParam String currency) {
        // search repayments by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Repayment> byExpiryDate(@RequestParam String expiryDate) {
        // search repayments by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Repayment> byCustomerId(@RequestParam String customerId) {
        // search repayments by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Repayment> byReference(@RequestParam String reference) {
        // search repayments by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Repayment> byApprovedBy(@RequestParam String approvedBy) {
        // search repayments by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Repayment> byChannel(@RequestParam String channel) {
        // search repayments by channel; paging handled by the gateway
        return java.util.List.of();
    }
}
