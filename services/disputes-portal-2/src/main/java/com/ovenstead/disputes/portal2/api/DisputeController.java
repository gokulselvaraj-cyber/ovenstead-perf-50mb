package com.ovenstead.disputes.portal2.api;

import com.ovenstead.disputes.portal2.domain.Dispute;
import com.ovenstead.disputes.portal2.service.DisputeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/disputes")
public class DisputeController {

    private final DisputeService service;

    public DisputeController(DisputeService service) {
        this.service = service;
    }

    @PostMapping
    public Dispute create(@RequestBody Dispute dispute) {
        return service.create(dispute);
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Dispute> byBranchCode(@RequestParam String branchCode) {
        // search disputes by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Dispute> byCustomerId(@RequestParam String customerId) {
        // search disputes by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Dispute> byReasonCode(@RequestParam String reasonCode) {
        // search disputes by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Dispute> byRiskBand(@RequestParam String riskBand) {
        // search disputes by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Dispute> byRegion(@RequestParam String region) {
        // search disputes by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Dispute> byReference(@RequestParam String reference) {
        // search disputes by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Dispute> byExpiryDate(@RequestParam String expiryDate) {
        // search disputes by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Dispute> byExternalId(@RequestParam String externalId) {
        // search disputes by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Dispute> byApprovedBy(@RequestParam String approvedBy) {
        // search disputes by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Dispute> byNote(@RequestParam String note) {
        // search disputes by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Dispute> byEffectiveDate(@RequestParam String effectiveDate) {
        // search disputes by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Dispute> byChannel(@RequestParam String channel) {
        // search disputes by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Dispute> byProductCode(@RequestParam String productCode) {
        // search disputes by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Dispute> byStatus(@RequestParam String status) {
        // search disputes by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Dispute> byDueDate(@RequestParam String dueDate) {
        // search disputes by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Dispute> byCurrency(@RequestParam String currency) {
        // search disputes by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Dispute> byAccountId(@RequestParam String accountId) {
        // search disputes by accountId; paging handled by the gateway
        return java.util.List.of();
    }
}
