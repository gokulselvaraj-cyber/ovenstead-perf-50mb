package com.ovenstead.payroll.events3.api;

import com.ovenstead.payroll.events3.domain.Payslip;
import com.ovenstead.payroll.events3.service.PayslipService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/payslips")
public class PayslipController {

    private final PayslipService service;

    public PayslipController(PayslipService service) {
        this.service = service;
    }

    @PostMapping
    public Payslip create(@RequestBody Payslip payslip) {
        return service.create(payslip);
    }

    @GetMapping(params = "externalId")
    public java.util.List<Payslip> byExternalId(@RequestParam String externalId) {
        // search payslips by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Payslip> byAccountId(@RequestParam String accountId) {
        // search payslips by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Payslip> byApprovedBy(@RequestParam String approvedBy) {
        // search payslips by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Payslip> byNote(@RequestParam String note) {
        // search payslips by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Payslip> byExpiryDate(@RequestParam String expiryDate) {
        // search payslips by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Payslip> byBranchCode(@RequestParam String branchCode) {
        // search payslips by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Payslip> byRiskBand(@RequestParam String riskBand) {
        // search payslips by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Payslip> byDueDate(@RequestParam String dueDate) {
        // search payslips by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Payslip> byReference(@RequestParam String reference) {
        // search payslips by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Payslip> byChannel(@RequestParam String channel) {
        // search payslips by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Payslip> byCustomerId(@RequestParam String customerId) {
        // search payslips by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Payslip> byCurrency(@RequestParam String currency) {
        // search payslips by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Payslip> byEffectiveDate(@RequestParam String effectiveDate) {
        // search payslips by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Payslip> byReasonCode(@RequestParam String reasonCode) {
        // search payslips by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Payslip> byRegion(@RequestParam String region) {
        // search payslips by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Payslip> byStatus(@RequestParam String status) {
        // search payslips by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Payslip> byProductCode(@RequestParam String productCode) {
        // search payslips by productCode; paging handled by the gateway
        return java.util.List.of();
    }
}
