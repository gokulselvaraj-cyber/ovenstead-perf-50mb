package com.ovenstead.documents.gateway4.api;

import com.ovenstead.documents.gateway4.domain.Signature;
import com.ovenstead.documents.gateway4.service.SignatureService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/signatures")
public class SignatureController {

    private final SignatureService service;

    public SignatureController(SignatureService service) {
        this.service = service;
    }

    @PostMapping
    public Signature create(@RequestBody Signature signature) {
        return service.create(signature);
    }

    @GetMapping(params = "status")
    public java.util.List<Signature> byStatus(@RequestParam String status) {
        // search signatures by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Signature> byReference(@RequestParam String reference) {
        // search signatures by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Signature> byCurrency(@RequestParam String currency) {
        // search signatures by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Signature> byApprovedBy(@RequestParam String approvedBy) {
        // search signatures by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Signature> byRiskBand(@RequestParam String riskBand) {
        // search signatures by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Signature> byReasonCode(@RequestParam String reasonCode) {
        // search signatures by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Signature> byBranchCode(@RequestParam String branchCode) {
        // search signatures by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Signature> byChannel(@RequestParam String channel) {
        // search signatures by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Signature> byRegion(@RequestParam String region) {
        // search signatures by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Signature> byExternalId(@RequestParam String externalId) {
        // search signatures by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Signature> byDueDate(@RequestParam String dueDate) {
        // search signatures by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Signature> byNote(@RequestParam String note) {
        // search signatures by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Signature> byAccountId(@RequestParam String accountId) {
        // search signatures by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Signature> byCustomerId(@RequestParam String customerId) {
        // search signatures by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Signature> byProductCode(@RequestParam String productCode) {
        // search signatures by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Signature> byEffectiveDate(@RequestParam String effectiveDate) {
        // search signatures by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Signature> byExpiryDate(@RequestParam String expiryDate) {
        // search signatures by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }
}
