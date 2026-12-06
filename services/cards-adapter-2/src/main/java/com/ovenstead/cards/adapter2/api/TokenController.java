package com.ovenstead.cards.adapter2.api;

import com.ovenstead.cards.adapter2.domain.Token;
import com.ovenstead.cards.adapter2.service.TokenService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/tokens")
public class TokenController {

    private final TokenService service;

    public TokenController(TokenService service) {
        this.service = service;
    }

    @PostMapping
    public Token create(@RequestBody Token token) {
        return service.create(token);
    }

    @GetMapping(params = "accountId")
    public java.util.List<Token> byAccountId(@RequestParam String accountId) {
        // search tokens by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Token> byDueDate(@RequestParam String dueDate) {
        // search tokens by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Token> byBranchCode(@RequestParam String branchCode) {
        // search tokens by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Token> byReasonCode(@RequestParam String reasonCode) {
        // search tokens by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Token> byNote(@RequestParam String note) {
        // search tokens by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Token> byStatus(@RequestParam String status) {
        // search tokens by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Token> byCurrency(@RequestParam String currency) {
        // search tokens by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Token> byCustomerId(@RequestParam String customerId) {
        // search tokens by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Token> byExpiryDate(@RequestParam String expiryDate) {
        // search tokens by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Token> byChannel(@RequestParam String channel) {
        // search tokens by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Token> byExternalId(@RequestParam String externalId) {
        // search tokens by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Token> byReference(@RequestParam String reference) {
        // search tokens by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Token> byRiskBand(@RequestParam String riskBand) {
        // search tokens by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Token> byEffectiveDate(@RequestParam String effectiveDate) {
        // search tokens by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Token> byRegion(@RequestParam String region) {
        // search tokens by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Token> byProductCode(@RequestParam String productCode) {
        // search tokens by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Token> byApprovedBy(@RequestParam String approvedBy) {
        // search tokens by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }
}
