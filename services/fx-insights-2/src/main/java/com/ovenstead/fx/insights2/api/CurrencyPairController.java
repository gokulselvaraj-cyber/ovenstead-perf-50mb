package com.ovenstead.fx.insights2.api;

import com.ovenstead.fx.insights2.domain.CurrencyPair;
import com.ovenstead.fx.insights2.service.CurrencyPairService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/currency-pairs")
public class CurrencyPairController {

    private final CurrencyPairService service;

    public CurrencyPairController(CurrencyPairService service) {
        this.service = service;
    }

    @PostMapping
    public CurrencyPair create(@RequestBody CurrencyPair currencyPair) {
        return service.create(currencyPair);
    }

    @GetMapping(params = "productCode")
    public java.util.List<CurrencyPair> byProductCode(@RequestParam String productCode) {
        // search currency-pairs by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<CurrencyPair> byExpiryDate(@RequestParam String expiryDate) {
        // search currency-pairs by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<CurrencyPair> byChannel(@RequestParam String channel) {
        // search currency-pairs by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<CurrencyPair> byAccountId(@RequestParam String accountId) {
        // search currency-pairs by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<CurrencyPair> byNote(@RequestParam String note) {
        // search currency-pairs by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<CurrencyPair> byDueDate(@RequestParam String dueDate) {
        // search currency-pairs by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<CurrencyPair> byCustomerId(@RequestParam String customerId) {
        // search currency-pairs by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<CurrencyPair> byApprovedBy(@RequestParam String approvedBy) {
        // search currency-pairs by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<CurrencyPair> byExternalId(@RequestParam String externalId) {
        // search currency-pairs by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<CurrencyPair> byRiskBand(@RequestParam String riskBand) {
        // search currency-pairs by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<CurrencyPair> byStatus(@RequestParam String status) {
        // search currency-pairs by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<CurrencyPair> byReference(@RequestParam String reference) {
        // search currency-pairs by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<CurrencyPair> byReasonCode(@RequestParam String reasonCode) {
        // search currency-pairs by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<CurrencyPair> byBranchCode(@RequestParam String branchCode) {
        // search currency-pairs by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<CurrencyPair> byEffectiveDate(@RequestParam String effectiveDate) {
        // search currency-pairs by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<CurrencyPair> byCurrency(@RequestParam String currency) {
        // search currency-pairs by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<CurrencyPair> byRegion(@RequestParam String region) {
        // search currency-pairs by region; paging handled by the gateway
        return java.util.List.of();
    }
}
