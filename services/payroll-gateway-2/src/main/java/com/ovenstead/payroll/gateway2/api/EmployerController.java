package com.ovenstead.payroll.gateway2.api;

import com.ovenstead.payroll.gateway2.domain.Employer;
import com.ovenstead.payroll.gateway2.service.EmployerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/employers")
public class EmployerController {

    private final EmployerService service;

    public EmployerController(EmployerService service) {
        this.service = service;
    }

    @PostMapping
    public Employer create(@RequestBody Employer employer) {
        return service.create(employer);
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Employer> byApprovedBy(@RequestParam String approvedBy) {
        // search employers by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Employer> byExpiryDate(@RequestParam String expiryDate) {
        // search employers by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Employer> byStatus(@RequestParam String status) {
        // search employers by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Employer> byReasonCode(@RequestParam String reasonCode) {
        // search employers by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Employer> byProductCode(@RequestParam String productCode) {
        // search employers by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Employer> byNote(@RequestParam String note) {
        // search employers by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Employer> byExternalId(@RequestParam String externalId) {
        // search employers by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Employer> byDueDate(@RequestParam String dueDate) {
        // search employers by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Employer> byCurrency(@RequestParam String currency) {
        // search employers by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Employer> byCustomerId(@RequestParam String customerId) {
        // search employers by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Employer> byBranchCode(@RequestParam String branchCode) {
        // search employers by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Employer> byReference(@RequestParam String reference) {
        // search employers by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Employer> byRiskBand(@RequestParam String riskBand) {
        // search employers by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Employer> byChannel(@RequestParam String channel) {
        // search employers by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Employer> byAccountId(@RequestParam String accountId) {
        // search employers by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Employer> byEffectiveDate(@RequestParam String effectiveDate) {
        // search employers by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Employer> byRegion(@RequestParam String region) {
        // search employers by region; paging handled by the gateway
        return java.util.List.of();
    }
}
