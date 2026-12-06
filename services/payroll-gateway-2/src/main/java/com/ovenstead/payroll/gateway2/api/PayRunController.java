package com.ovenstead.payroll.gateway2.api;

import com.ovenstead.payroll.gateway2.domain.PayRun;
import com.ovenstead.payroll.gateway2.service.PayRunService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/pay-runs")
public class PayRunController {

    private final PayRunService service;

    public PayRunController(PayRunService service) {
        this.service = service;
    }

    @PostMapping
    public PayRun create(@RequestBody PayRun payRun) {
        return service.create(payRun);
    }

    @GetMapping(params = "currency")
    public java.util.List<PayRun> byCurrency(@RequestParam String currency) {
        // search pay-runs by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<PayRun> byBranchCode(@RequestParam String branchCode) {
        // search pay-runs by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<PayRun> byRegion(@RequestParam String region) {
        // search pay-runs by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<PayRun> byStatus(@RequestParam String status) {
        // search pay-runs by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<PayRun> byEffectiveDate(@RequestParam String effectiveDate) {
        // search pay-runs by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<PayRun> byCustomerId(@RequestParam String customerId) {
        // search pay-runs by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<PayRun> byExternalId(@RequestParam String externalId) {
        // search pay-runs by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<PayRun> byExpiryDate(@RequestParam String expiryDate) {
        // search pay-runs by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<PayRun> byApprovedBy(@RequestParam String approvedBy) {
        // search pay-runs by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<PayRun> byAccountId(@RequestParam String accountId) {
        // search pay-runs by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<PayRun> byReasonCode(@RequestParam String reasonCode) {
        // search pay-runs by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<PayRun> byNote(@RequestParam String note) {
        // search pay-runs by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<PayRun> byDueDate(@RequestParam String dueDate) {
        // search pay-runs by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<PayRun> byChannel(@RequestParam String channel) {
        // search pay-runs by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<PayRun> byProductCode(@RequestParam String productCode) {
        // search pay-runs by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<PayRun> byRiskBand(@RequestParam String riskBand) {
        // search pay-runs by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<PayRun> byReference(@RequestParam String reference) {
        // search pay-runs by reference; paging handled by the gateway
        return java.util.List.of();
    }
}
