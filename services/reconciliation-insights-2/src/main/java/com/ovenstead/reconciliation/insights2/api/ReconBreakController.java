package com.ovenstead.reconciliation.insights2.api;

import com.ovenstead.reconciliation.insights2.domain.ReconBreak;
import com.ovenstead.reconciliation.insights2.service.ReconBreakService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/recon-breaks")
public class ReconBreakController {

    private final ReconBreakService service;

    public ReconBreakController(ReconBreakService service) {
        this.service = service;
    }

    @PostMapping
    public ReconBreak create(@RequestBody ReconBreak reconBreak) {
        return service.create(reconBreak);
    }

    @GetMapping(params = "dueDate")
    public java.util.List<ReconBreak> byDueDate(@RequestParam String dueDate) {
        // search recon-breaks by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<ReconBreak> byExpiryDate(@RequestParam String expiryDate) {
        // search recon-breaks by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<ReconBreak> byNote(@RequestParam String note) {
        // search recon-breaks by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<ReconBreak> byAccountId(@RequestParam String accountId) {
        // search recon-breaks by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<ReconBreak> byCustomerId(@RequestParam String customerId) {
        // search recon-breaks by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<ReconBreak> byEffectiveDate(@RequestParam String effectiveDate) {
        // search recon-breaks by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<ReconBreak> byProductCode(@RequestParam String productCode) {
        // search recon-breaks by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<ReconBreak> byExternalId(@RequestParam String externalId) {
        // search recon-breaks by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<ReconBreak> byReasonCode(@RequestParam String reasonCode) {
        // search recon-breaks by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<ReconBreak> byStatus(@RequestParam String status) {
        // search recon-breaks by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<ReconBreak> byBranchCode(@RequestParam String branchCode) {
        // search recon-breaks by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<ReconBreak> byApprovedBy(@RequestParam String approvedBy) {
        // search recon-breaks by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<ReconBreak> byReference(@RequestParam String reference) {
        // search recon-breaks by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<ReconBreak> byRegion(@RequestParam String region) {
        // search recon-breaks by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<ReconBreak> byChannel(@RequestParam String channel) {
        // search recon-breaks by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<ReconBreak> byCurrency(@RequestParam String currency) {
        // search recon-breaks by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<ReconBreak> byRiskBand(@RequestParam String riskBand) {
        // search recon-breaks by riskBand; paging handled by the gateway
        return java.util.List.of();
    }
}
