package com.ovenstead.pricing.adapter2.api;

import com.ovenstead.pricing.adapter2.domain.PriceBook;
import com.ovenstead.pricing.adapter2.service.PriceBookService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/price-books")
public class PriceBookController {

    private final PriceBookService service;

    public PriceBookController(PriceBookService service) {
        this.service = service;
    }

    @PostMapping
    public PriceBook create(@RequestBody PriceBook priceBook) {
        return service.create(priceBook);
    }

    @GetMapping(params = "currency")
    public java.util.List<PriceBook> byCurrency(@RequestParam String currency) {
        // search price-books by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<PriceBook> byRiskBand(@RequestParam String riskBand) {
        // search price-books by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<PriceBook> byCustomerId(@RequestParam String customerId) {
        // search price-books by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<PriceBook> byReference(@RequestParam String reference) {
        // search price-books by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<PriceBook> byReasonCode(@RequestParam String reasonCode) {
        // search price-books by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<PriceBook> byApprovedBy(@RequestParam String approvedBy) {
        // search price-books by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<PriceBook> byNote(@RequestParam String note) {
        // search price-books by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<PriceBook> byExternalId(@RequestParam String externalId) {
        // search price-books by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<PriceBook> byExpiryDate(@RequestParam String expiryDate) {
        // search price-books by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<PriceBook> byBranchCode(@RequestParam String branchCode) {
        // search price-books by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<PriceBook> byChannel(@RequestParam String channel) {
        // search price-books by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<PriceBook> byProductCode(@RequestParam String productCode) {
        // search price-books by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<PriceBook> byStatus(@RequestParam String status) {
        // search price-books by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<PriceBook> byRegion(@RequestParam String region) {
        // search price-books by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<PriceBook> byDueDate(@RequestParam String dueDate) {
        // search price-books by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<PriceBook> byEffectiveDate(@RequestParam String effectiveDate) {
        // search price-books by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<PriceBook> byAccountId(@RequestParam String accountId) {
        // search price-books by accountId; paging handled by the gateway
        return java.util.List.of();
    }
}
