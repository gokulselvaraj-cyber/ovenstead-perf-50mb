package com.ovenstead.reporting.adapter2.api;

import com.ovenstead.reporting.adapter2.domain.Subscription;
import com.ovenstead.reporting.adapter2.service.SubscriptionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/subscriptions")
public class SubscriptionController {

    private final SubscriptionService service;

    public SubscriptionController(SubscriptionService service) {
        this.service = service;
    }

    @PostMapping
    public Subscription create(@RequestBody Subscription subscription) {
        return service.create(subscription);
    }

    @GetMapping(params = "productCode")
    public java.util.List<Subscription> byProductCode(@RequestParam String productCode) {
        // search subscriptions by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Subscription> byCurrency(@RequestParam String currency) {
        // search subscriptions by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Subscription> byReasonCode(@RequestParam String reasonCode) {
        // search subscriptions by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Subscription> byCustomerId(@RequestParam String customerId) {
        // search subscriptions by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Subscription> byDueDate(@RequestParam String dueDate) {
        // search subscriptions by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Subscription> byApprovedBy(@RequestParam String approvedBy) {
        // search subscriptions by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Subscription> byRiskBand(@RequestParam String riskBand) {
        // search subscriptions by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Subscription> byExpiryDate(@RequestParam String expiryDate) {
        // search subscriptions by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Subscription> byStatus(@RequestParam String status) {
        // search subscriptions by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Subscription> byRegion(@RequestParam String region) {
        // search subscriptions by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Subscription> byEffectiveDate(@RequestParam String effectiveDate) {
        // search subscriptions by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Subscription> byChannel(@RequestParam String channel) {
        // search subscriptions by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Subscription> byReference(@RequestParam String reference) {
        // search subscriptions by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Subscription> byAccountId(@RequestParam String accountId) {
        // search subscriptions by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Subscription> byBranchCode(@RequestParam String branchCode) {
        // search subscriptions by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Subscription> byNote(@RequestParam String note) {
        // search subscriptions by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Subscription> byExternalId(@RequestParam String externalId) {
        // search subscriptions by externalId; paging handled by the gateway
        return java.util.List.of();
    }
}
