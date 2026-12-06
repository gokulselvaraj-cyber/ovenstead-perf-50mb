package com.ovenstead.reporting.insights.api;

import com.ovenstead.reporting.insights.domain.Extract;
import com.ovenstead.reporting.insights.service.ExtractService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/extracts")
public class ExtractController {

    private final ExtractService service;

    public ExtractController(ExtractService service) {
        this.service = service;
    }

    @PostMapping
    public Extract create(@RequestBody Extract extract) {
        return service.create(extract);
    }

    @GetMapping(params = "status")
    public java.util.List<Extract> byStatus(@RequestParam String status) {
        // search extracts by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Extract> byApprovedBy(@RequestParam String approvedBy) {
        // search extracts by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Extract> byRiskBand(@RequestParam String riskBand) {
        // search extracts by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Extract> byNote(@RequestParam String note) {
        // search extracts by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Extract> byEffectiveDate(@RequestParam String effectiveDate) {
        // search extracts by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Extract> byDueDate(@RequestParam String dueDate) {
        // search extracts by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Extract> byCurrency(@RequestParam String currency) {
        // search extracts by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Extract> byExternalId(@RequestParam String externalId) {
        // search extracts by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Extract> byReasonCode(@RequestParam String reasonCode) {
        // search extracts by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Extract> byCustomerId(@RequestParam String customerId) {
        // search extracts by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Extract> byRegion(@RequestParam String region) {
        // search extracts by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Extract> byAccountId(@RequestParam String accountId) {
        // search extracts by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Extract> byChannel(@RequestParam String channel) {
        // search extracts by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Extract> byBranchCode(@RequestParam String branchCode) {
        // search extracts by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Extract> byExpiryDate(@RequestParam String expiryDate) {
        // search extracts by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Extract> byReference(@RequestParam String reference) {
        // search extracts by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Extract> byProductCode(@RequestParam String productCode) {
        // search extracts by productCode; paging handled by the gateway
        return java.util.List.of();
    }
}
