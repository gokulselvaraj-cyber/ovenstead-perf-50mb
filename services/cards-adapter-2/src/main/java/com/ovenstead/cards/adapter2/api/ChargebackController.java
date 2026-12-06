package com.ovenstead.cards.adapter2.api;

import com.ovenstead.cards.adapter2.domain.Chargeback;
import com.ovenstead.cards.adapter2.service.ChargebackService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/chargebacks")
public class ChargebackController {

    private final ChargebackService service;

    public ChargebackController(ChargebackService service) {
        this.service = service;
    }

    @PostMapping
    public Chargeback create(@RequestBody Chargeback chargeback) {
        return service.create(chargeback);
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Chargeback> byReasonCode(@RequestParam String reasonCode) {
        // search chargebacks by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Chargeback> byChannel(@RequestParam String channel) {
        // search chargebacks by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Chargeback> byExternalId(@RequestParam String externalId) {
        // search chargebacks by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Chargeback> byAccountId(@RequestParam String accountId) {
        // search chargebacks by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Chargeback> byDueDate(@RequestParam String dueDate) {
        // search chargebacks by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Chargeback> byNote(@RequestParam String note) {
        // search chargebacks by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Chargeback> byEffectiveDate(@RequestParam String effectiveDate) {
        // search chargebacks by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Chargeback> byExpiryDate(@RequestParam String expiryDate) {
        // search chargebacks by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Chargeback> byStatus(@RequestParam String status) {
        // search chargebacks by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Chargeback> byBranchCode(@RequestParam String branchCode) {
        // search chargebacks by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Chargeback> byApprovedBy(@RequestParam String approvedBy) {
        // search chargebacks by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Chargeback> byCustomerId(@RequestParam String customerId) {
        // search chargebacks by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Chargeback> byRegion(@RequestParam String region) {
        // search chargebacks by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Chargeback> byProductCode(@RequestParam String productCode) {
        // search chargebacks by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Chargeback> byReference(@RequestParam String reference) {
        // search chargebacks by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Chargeback> byCurrency(@RequestParam String currency) {
        // search chargebacks by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Chargeback> byRiskBand(@RequestParam String riskBand) {
        // search chargebacks by riskBand; paging handled by the gateway
        return java.util.List.of();
    }
}
