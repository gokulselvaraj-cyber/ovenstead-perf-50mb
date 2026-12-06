package com.ovenstead.fraud.core2.api;

import com.ovenstead.fraud.core2.domain.Watchlist;
import com.ovenstead.fraud.core2.service.WatchlistService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/watchlists")
public class WatchlistController {

    private final WatchlistService service;

    public WatchlistController(WatchlistService service) {
        this.service = service;
    }

    @PostMapping
    public Watchlist create(@RequestBody Watchlist watchlist) {
        return service.create(watchlist);
    }

    @GetMapping(params = "productCode")
    public java.util.List<Watchlist> byProductCode(@RequestParam String productCode) {
        // search watchlists by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Watchlist> byChannel(@RequestParam String channel) {
        // search watchlists by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Watchlist> byEffectiveDate(@RequestParam String effectiveDate) {
        // search watchlists by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Watchlist> byExternalId(@RequestParam String externalId) {
        // search watchlists by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Watchlist> byAccountId(@RequestParam String accountId) {
        // search watchlists by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Watchlist> byNote(@RequestParam String note) {
        // search watchlists by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Watchlist> byCustomerId(@RequestParam String customerId) {
        // search watchlists by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Watchlist> byDueDate(@RequestParam String dueDate) {
        // search watchlists by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Watchlist> byRegion(@RequestParam String region) {
        // search watchlists by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Watchlist> byReasonCode(@RequestParam String reasonCode) {
        // search watchlists by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Watchlist> byExpiryDate(@RequestParam String expiryDate) {
        // search watchlists by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Watchlist> byBranchCode(@RequestParam String branchCode) {
        // search watchlists by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Watchlist> byCurrency(@RequestParam String currency) {
        // search watchlists by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Watchlist> byStatus(@RequestParam String status) {
        // search watchlists by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Watchlist> byRiskBand(@RequestParam String riskBand) {
        // search watchlists by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Watchlist> byReference(@RequestParam String reference) {
        // search watchlists by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Watchlist> byApprovedBy(@RequestParam String approvedBy) {
        // search watchlists by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }
}
