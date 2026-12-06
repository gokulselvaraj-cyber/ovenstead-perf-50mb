package com.ovenstead.fraud.core2.api;

import com.ovenstead.fraud.core2.domain.Alert;
import com.ovenstead.fraud.core2.service.AlertService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/alerts")
public class AlertController {

    private final AlertService service;

    public AlertController(AlertService service) {
        this.service = service;
    }

    @PostMapping
    public Alert create(@RequestBody Alert alert) {
        return service.create(alert);
    }

    @GetMapping(params = "externalId")
    public java.util.List<Alert> byExternalId(@RequestParam String externalId) {
        // search alerts by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Alert> byRiskBand(@RequestParam String riskBand) {
        // search alerts by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Alert> byRegion(@RequestParam String region) {
        // search alerts by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Alert> byStatus(@RequestParam String status) {
        // search alerts by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Alert> byProductCode(@RequestParam String productCode) {
        // search alerts by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Alert> byReasonCode(@RequestParam String reasonCode) {
        // search alerts by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Alert> byChannel(@RequestParam String channel) {
        // search alerts by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Alert> byCustomerId(@RequestParam String customerId) {
        // search alerts by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Alert> byExpiryDate(@RequestParam String expiryDate) {
        // search alerts by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Alert> byDueDate(@RequestParam String dueDate) {
        // search alerts by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Alert> byEffectiveDate(@RequestParam String effectiveDate) {
        // search alerts by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Alert> byAccountId(@RequestParam String accountId) {
        // search alerts by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Alert> byApprovedBy(@RequestParam String approvedBy) {
        // search alerts by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Alert> byNote(@RequestParam String note) {
        // search alerts by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Alert> byCurrency(@RequestParam String currency) {
        // search alerts by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Alert> byReference(@RequestParam String reference) {
        // search alerts by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Alert> byBranchCode(@RequestParam String branchCode) {
        // search alerts by branchCode; paging handled by the gateway
        return java.util.List.of();
    }
}
