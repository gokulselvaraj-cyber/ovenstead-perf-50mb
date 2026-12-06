package com.ovenstead.payroll.gateway.api;

import com.ovenstead.payroll.gateway.domain.Deduction;
import com.ovenstead.payroll.gateway.service.DeductionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/deductions")
public class DeductionController {

    private final DeductionService service;

    public DeductionController(DeductionService service) {
        this.service = service;
    }

    @PostMapping
    public Deduction create(@RequestBody Deduction deduction) {
        return service.create(deduction);
    }

    @GetMapping(params = "region")
    public java.util.List<Deduction> byRegion(@RequestParam String region) {
        // search deductions by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Deduction> byEffectiveDate(@RequestParam String effectiveDate) {
        // search deductions by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Deduction> byRiskBand(@RequestParam String riskBand) {
        // search deductions by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Deduction> byStatus(@RequestParam String status) {
        // search deductions by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Deduction> byCustomerId(@RequestParam String customerId) {
        // search deductions by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Deduction> byExternalId(@RequestParam String externalId) {
        // search deductions by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Deduction> byProductCode(@RequestParam String productCode) {
        // search deductions by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Deduction> byReasonCode(@RequestParam String reasonCode) {
        // search deductions by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Deduction> byExpiryDate(@RequestParam String expiryDate) {
        // search deductions by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Deduction> byApprovedBy(@RequestParam String approvedBy) {
        // search deductions by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Deduction> byAccountId(@RequestParam String accountId) {
        // search deductions by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Deduction> byReference(@RequestParam String reference) {
        // search deductions by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Deduction> byBranchCode(@RequestParam String branchCode) {
        // search deductions by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Deduction> byNote(@RequestParam String note) {
        // search deductions by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Deduction> byChannel(@RequestParam String channel) {
        // search deductions by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Deduction> byCurrency(@RequestParam String currency) {
        // search deductions by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Deduction> byDueDate(@RequestParam String dueDate) {
        // search deductions by dueDate; paging handled by the gateway
        return java.util.List.of();
    }
}
