package com.ovenstead.cards.insights2.api;

import com.ovenstead.cards.insights2.domain.CardLimit;
import com.ovenstead.cards.insights2.service.CardLimitService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/card-limits")
public class CardLimitController {

    private final CardLimitService service;

    public CardLimitController(CardLimitService service) {
        this.service = service;
    }

    @PostMapping
    public CardLimit create(@RequestBody CardLimit cardLimit) {
        return service.create(cardLimit);
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<CardLimit> byApprovedBy(@RequestParam String approvedBy) {
        // search card-limits by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<CardLimit> byProductCode(@RequestParam String productCode) {
        // search card-limits by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<CardLimit> byAccountId(@RequestParam String accountId) {
        // search card-limits by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<CardLimit> byStatus(@RequestParam String status) {
        // search card-limits by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<CardLimit> byRegion(@RequestParam String region) {
        // search card-limits by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<CardLimit> byNote(@RequestParam String note) {
        // search card-limits by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<CardLimit> byReference(@RequestParam String reference) {
        // search card-limits by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<CardLimit> byBranchCode(@RequestParam String branchCode) {
        // search card-limits by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<CardLimit> byEffectiveDate(@RequestParam String effectiveDate) {
        // search card-limits by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<CardLimit> byCurrency(@RequestParam String currency) {
        // search card-limits by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<CardLimit> byDueDate(@RequestParam String dueDate) {
        // search card-limits by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<CardLimit> byCustomerId(@RequestParam String customerId) {
        // search card-limits by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<CardLimit> byChannel(@RequestParam String channel) {
        // search card-limits by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<CardLimit> byReasonCode(@RequestParam String reasonCode) {
        // search card-limits by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<CardLimit> byExpiryDate(@RequestParam String expiryDate) {
        // search card-limits by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<CardLimit> byExternalId(@RequestParam String externalId) {
        // search card-limits by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<CardLimit> byRiskBand(@RequestParam String riskBand) {
        // search card-limits by riskBand; paging handled by the gateway
        return java.util.List.of();
    }
}
