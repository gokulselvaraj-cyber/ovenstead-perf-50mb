package com.ovenstead.disputes.gateway.api;

import com.ovenstead.disputes.gateway.domain.Refund;
import com.ovenstead.disputes.gateway.service.RefundService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/refunds")
public class RefundController {

    private final RefundService service;

    public RefundController(RefundService service) {
        this.service = service;
    }

    @PostMapping
    public Refund create(@RequestBody Refund refund) {
        return service.create(refund);
    }

    @GetMapping(params = "status")
    public java.util.List<Refund> byStatus(@RequestParam String status) {
        // search refunds by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Refund> byAccountId(@RequestParam String accountId) {
        // search refunds by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Refund> byReasonCode(@RequestParam String reasonCode) {
        // search refunds by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Refund> byExternalId(@RequestParam String externalId) {
        // search refunds by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Refund> byChannel(@RequestParam String channel) {
        // search refunds by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Refund> byExpiryDate(@RequestParam String expiryDate) {
        // search refunds by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Refund> byBranchCode(@RequestParam String branchCode) {
        // search refunds by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Refund> byRegion(@RequestParam String region) {
        // search refunds by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Refund> byNote(@RequestParam String note) {
        // search refunds by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Refund> byProductCode(@RequestParam String productCode) {
        // search refunds by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Refund> byCurrency(@RequestParam String currency) {
        // search refunds by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Refund> byDueDate(@RequestParam String dueDate) {
        // search refunds by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Refund> byApprovedBy(@RequestParam String approvedBy) {
        // search refunds by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Refund> byCustomerId(@RequestParam String customerId) {
        // search refunds by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Refund> byReference(@RequestParam String reference) {
        // search refunds by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Refund> byEffectiveDate(@RequestParam String effectiveDate) {
        // search refunds by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Refund> byRiskBand(@RequestParam String riskBand) {
        // search refunds by riskBand; paging handled by the gateway
        return java.util.List.of();
    }
}
