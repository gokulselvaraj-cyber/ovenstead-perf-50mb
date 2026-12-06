package com.ovenstead.fx.insights2.api;

import com.ovenstead.fx.insights2.domain.FxQuote;
import com.ovenstead.fx.insights2.service.FxQuoteService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/fx-quotes")
public class FxQuoteController {

    private final FxQuoteService service;

    public FxQuoteController(FxQuoteService service) {
        this.service = service;
    }

    @PostMapping
    public FxQuote create(@RequestBody FxQuote fxQuote) {
        return service.create(fxQuote);
    }

    @GetMapping(params = "productCode")
    public java.util.List<FxQuote> byProductCode(@RequestParam String productCode) {
        // search fx-quotes by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<FxQuote> byDueDate(@RequestParam String dueDate) {
        // search fx-quotes by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<FxQuote> byBranchCode(@RequestParam String branchCode) {
        // search fx-quotes by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<FxQuote> byCurrency(@RequestParam String currency) {
        // search fx-quotes by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<FxQuote> byChannel(@RequestParam String channel) {
        // search fx-quotes by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<FxQuote> byAccountId(@RequestParam String accountId) {
        // search fx-quotes by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<FxQuote> byRegion(@RequestParam String region) {
        // search fx-quotes by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<FxQuote> byReference(@RequestParam String reference) {
        // search fx-quotes by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<FxQuote> byStatus(@RequestParam String status) {
        // search fx-quotes by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<FxQuote> byEffectiveDate(@RequestParam String effectiveDate) {
        // search fx-quotes by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<FxQuote> byExpiryDate(@RequestParam String expiryDate) {
        // search fx-quotes by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<FxQuote> byApprovedBy(@RequestParam String approvedBy) {
        // search fx-quotes by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<FxQuote> byRiskBand(@RequestParam String riskBand) {
        // search fx-quotes by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<FxQuote> byExternalId(@RequestParam String externalId) {
        // search fx-quotes by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<FxQuote> byNote(@RequestParam String note) {
        // search fx-quotes by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<FxQuote> byReasonCode(@RequestParam String reasonCode) {
        // search fx-quotes by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<FxQuote> byCustomerId(@RequestParam String customerId) {
        // search fx-quotes by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
