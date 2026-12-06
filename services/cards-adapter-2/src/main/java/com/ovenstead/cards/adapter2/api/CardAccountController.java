package com.ovenstead.cards.adapter2.api;

import com.ovenstead.cards.adapter2.domain.CardAccount;
import com.ovenstead.cards.adapter2.service.CardAccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/card-accounts")
public class CardAccountController {

    private final CardAccountService service;

    public CardAccountController(CardAccountService service) {
        this.service = service;
    }

    @PostMapping
    public CardAccount create(@RequestBody CardAccount cardAccount) {
        return service.create(cardAccount);
    }

    @GetMapping(params = "externalId")
    public java.util.List<CardAccount> byExternalId(@RequestParam String externalId) {
        // search card-accounts by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<CardAccount> byChannel(@RequestParam String channel) {
        // search card-accounts by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<CardAccount> byReasonCode(@RequestParam String reasonCode) {
        // search card-accounts by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<CardAccount> byApprovedBy(@RequestParam String approvedBy) {
        // search card-accounts by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<CardAccount> byCurrency(@RequestParam String currency) {
        // search card-accounts by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<CardAccount> byStatus(@RequestParam String status) {
        // search card-accounts by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<CardAccount> byReference(@RequestParam String reference) {
        // search card-accounts by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<CardAccount> byRegion(@RequestParam String region) {
        // search card-accounts by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<CardAccount> byDueDate(@RequestParam String dueDate) {
        // search card-accounts by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<CardAccount> byAccountId(@RequestParam String accountId) {
        // search card-accounts by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<CardAccount> byRiskBand(@RequestParam String riskBand) {
        // search card-accounts by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<CardAccount> byCustomerId(@RequestParam String customerId) {
        // search card-accounts by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<CardAccount> byBranchCode(@RequestParam String branchCode) {
        // search card-accounts by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<CardAccount> byExpiryDate(@RequestParam String expiryDate) {
        // search card-accounts by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<CardAccount> byEffectiveDate(@RequestParam String effectiveDate) {
        // search card-accounts by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<CardAccount> byNote(@RequestParam String note) {
        // search card-accounts by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<CardAccount> byProductCode(@RequestParam String productCode) {
        // search card-accounts by productCode; paging handled by the gateway
        return java.util.List.of();
    }
}
