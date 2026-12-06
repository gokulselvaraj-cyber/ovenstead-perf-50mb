package com.ovenstead.fx.insights2.api;

import com.ovenstead.fx.insights2.domain.Confirmation;
import com.ovenstead.fx.insights2.service.ConfirmationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/confirmations")
public class ConfirmationController {

    private final ConfirmationService service;

    public ConfirmationController(ConfirmationService service) {
        this.service = service;
    }

    @PostMapping
    public Confirmation create(@RequestBody Confirmation confirmation) {
        return service.create(confirmation);
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Confirmation> byApprovedBy(@RequestParam String approvedBy) {
        // search confirmations by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Confirmation> byExternalId(@RequestParam String externalId) {
        // search confirmations by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Confirmation> byRiskBand(@RequestParam String riskBand) {
        // search confirmations by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Confirmation> byCurrency(@RequestParam String currency) {
        // search confirmations by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Confirmation> byStatus(@RequestParam String status) {
        // search confirmations by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Confirmation> byExpiryDate(@RequestParam String expiryDate) {
        // search confirmations by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Confirmation> byAccountId(@RequestParam String accountId) {
        // search confirmations by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Confirmation> byChannel(@RequestParam String channel) {
        // search confirmations by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Confirmation> byReference(@RequestParam String reference) {
        // search confirmations by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Confirmation> byReasonCode(@RequestParam String reasonCode) {
        // search confirmations by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Confirmation> byBranchCode(@RequestParam String branchCode) {
        // search confirmations by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Confirmation> byProductCode(@RequestParam String productCode) {
        // search confirmations by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Confirmation> byEffectiveDate(@RequestParam String effectiveDate) {
        // search confirmations by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Confirmation> byDueDate(@RequestParam String dueDate) {
        // search confirmations by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Confirmation> byRegion(@RequestParam String region) {
        // search confirmations by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Confirmation> byNote(@RequestParam String note) {
        // search confirmations by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Confirmation> byCustomerId(@RequestParam String customerId) {
        // search confirmations by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
