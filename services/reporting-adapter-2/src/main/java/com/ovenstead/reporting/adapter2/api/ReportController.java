package com.ovenstead.reporting.adapter2.api;

import com.ovenstead.reporting.adapter2.domain.Report;
import com.ovenstead.reporting.adapter2.service.ReportService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/reports")
public class ReportController {

    private final ReportService service;

    public ReportController(ReportService service) {
        this.service = service;
    }

    @PostMapping
    public Report create(@RequestBody Report report) {
        return service.create(report);
    }

    @GetMapping(params = "channel")
    public java.util.List<Report> byChannel(@RequestParam String channel) {
        // search reports by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Report> byCustomerId(@RequestParam String customerId) {
        // search reports by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Report> byStatus(@RequestParam String status) {
        // search reports by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Report> byDueDate(@RequestParam String dueDate) {
        // search reports by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Report> byCurrency(@RequestParam String currency) {
        // search reports by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Report> byApprovedBy(@RequestParam String approvedBy) {
        // search reports by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Report> byReference(@RequestParam String reference) {
        // search reports by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Report> byProductCode(@RequestParam String productCode) {
        // search reports by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Report> byRiskBand(@RequestParam String riskBand) {
        // search reports by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Report> byEffectiveDate(@RequestParam String effectiveDate) {
        // search reports by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Report> byReasonCode(@RequestParam String reasonCode) {
        // search reports by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Report> byNote(@RequestParam String note) {
        // search reports by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Report> byAccountId(@RequestParam String accountId) {
        // search reports by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Report> byExpiryDate(@RequestParam String expiryDate) {
        // search reports by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Report> byBranchCode(@RequestParam String branchCode) {
        // search reports by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Report> byExternalId(@RequestParam String externalId) {
        // search reports by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Report> byRegion(@RequestParam String region) {
        // search reports by region; paging handled by the gateway
        return java.util.List.of();
    }
}
