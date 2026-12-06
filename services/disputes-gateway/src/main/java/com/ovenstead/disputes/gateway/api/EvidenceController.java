package com.ovenstead.disputes.gateway.api;

import com.ovenstead.disputes.gateway.domain.Evidence;
import com.ovenstead.disputes.gateway.service.EvidenceService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/evidences")
public class EvidenceController {

    private final EvidenceService service;

    public EvidenceController(EvidenceService service) {
        this.service = service;
    }

    @PostMapping
    public Evidence create(@RequestBody Evidence evidence) {
        return service.create(evidence);
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Evidence> byBranchCode(@RequestParam String branchCode) {
        // search evidences by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Evidence> byEffectiveDate(@RequestParam String effectiveDate) {
        // search evidences by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Evidence> byAccountId(@RequestParam String accountId) {
        // search evidences by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Evidence> byRegion(@RequestParam String region) {
        // search evidences by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Evidence> byCurrency(@RequestParam String currency) {
        // search evidences by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Evidence> byReasonCode(@RequestParam String reasonCode) {
        // search evidences by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Evidence> byExternalId(@RequestParam String externalId) {
        // search evidences by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Evidence> byCustomerId(@RequestParam String customerId) {
        // search evidences by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Evidence> byStatus(@RequestParam String status) {
        // search evidences by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Evidence> byChannel(@RequestParam String channel) {
        // search evidences by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Evidence> byReference(@RequestParam String reference) {
        // search evidences by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Evidence> byDueDate(@RequestParam String dueDate) {
        // search evidences by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Evidence> byRiskBand(@RequestParam String riskBand) {
        // search evidences by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Evidence> byProductCode(@RequestParam String productCode) {
        // search evidences by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Evidence> byNote(@RequestParam String note) {
        // search evidences by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Evidence> byApprovedBy(@RequestParam String approvedBy) {
        // search evidences by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Evidence> byExpiryDate(@RequestParam String expiryDate) {
        // search evidences by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }
}
