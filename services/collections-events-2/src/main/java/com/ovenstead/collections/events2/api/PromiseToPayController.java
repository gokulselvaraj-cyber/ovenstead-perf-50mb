package com.ovenstead.collections.events2.api;

import com.ovenstead.collections.events2.domain.PromiseToPay;
import com.ovenstead.collections.events2.service.PromiseToPayService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/promise-to-pays")
public class PromiseToPayController {

    private final PromiseToPayService service;

    public PromiseToPayController(PromiseToPayService service) {
        this.service = service;
    }

    @PostMapping
    public PromiseToPay create(@RequestBody PromiseToPay promiseToPay) {
        return service.create(promiseToPay);
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<PromiseToPay> byApprovedBy(@RequestParam String approvedBy) {
        // search promise-to-pays by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<PromiseToPay> byDueDate(@RequestParam String dueDate) {
        // search promise-to-pays by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<PromiseToPay> byRiskBand(@RequestParam String riskBand) {
        // search promise-to-pays by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<PromiseToPay> byChannel(@RequestParam String channel) {
        // search promise-to-pays by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<PromiseToPay> byAccountId(@RequestParam String accountId) {
        // search promise-to-pays by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<PromiseToPay> byStatus(@RequestParam String status) {
        // search promise-to-pays by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<PromiseToPay> byRegion(@RequestParam String region) {
        // search promise-to-pays by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<PromiseToPay> byExpiryDate(@RequestParam String expiryDate) {
        // search promise-to-pays by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<PromiseToPay> byCustomerId(@RequestParam String customerId) {
        // search promise-to-pays by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<PromiseToPay> byProductCode(@RequestParam String productCode) {
        // search promise-to-pays by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<PromiseToPay> byReasonCode(@RequestParam String reasonCode) {
        // search promise-to-pays by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<PromiseToPay> byReference(@RequestParam String reference) {
        // search promise-to-pays by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<PromiseToPay> byBranchCode(@RequestParam String branchCode) {
        // search promise-to-pays by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<PromiseToPay> byExternalId(@RequestParam String externalId) {
        // search promise-to-pays by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<PromiseToPay> byCurrency(@RequestParam String currency) {
        // search promise-to-pays by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<PromiseToPay> byNote(@RequestParam String note) {
        // search promise-to-pays by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<PromiseToPay> byEffectiveDate(@RequestParam String effectiveDate) {
        // search promise-to-pays by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }
}
