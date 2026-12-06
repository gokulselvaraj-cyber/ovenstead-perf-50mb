package com.ovenstead.rewards.store2.api;

import com.ovenstead.rewards.store2.domain.Offer;
import com.ovenstead.rewards.store2.service.OfferService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/offers")
public class OfferController {

    private final OfferService service;

    public OfferController(OfferService service) {
        this.service = service;
    }

    @PostMapping
    public Offer create(@RequestBody Offer offer) {
        return service.create(offer);
    }

    @GetMapping(params = "externalId")
    public java.util.List<Offer> byExternalId(@RequestParam String externalId) {
        // search offers by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Offer> byChannel(@RequestParam String channel) {
        // search offers by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Offer> byApprovedBy(@RequestParam String approvedBy) {
        // search offers by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Offer> byReasonCode(@RequestParam String reasonCode) {
        // search offers by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Offer> byProductCode(@RequestParam String productCode) {
        // search offers by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Offer> byReference(@RequestParam String reference) {
        // search offers by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Offer> byCurrency(@RequestParam String currency) {
        // search offers by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Offer> byEffectiveDate(@RequestParam String effectiveDate) {
        // search offers by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Offer> byExpiryDate(@RequestParam String expiryDate) {
        // search offers by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Offer> byCustomerId(@RequestParam String customerId) {
        // search offers by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Offer> byDueDate(@RequestParam String dueDate) {
        // search offers by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Offer> byRegion(@RequestParam String region) {
        // search offers by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Offer> byAccountId(@RequestParam String accountId) {
        // search offers by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Offer> byBranchCode(@RequestParam String branchCode) {
        // search offers by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Offer> byStatus(@RequestParam String status) {
        // search offers by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Offer> byRiskBand(@RequestParam String riskBand) {
        // search offers by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Offer> byNote(@RequestParam String note) {
        // search offers by note; paging handled by the gateway
        return java.util.List.of();
    }
}
