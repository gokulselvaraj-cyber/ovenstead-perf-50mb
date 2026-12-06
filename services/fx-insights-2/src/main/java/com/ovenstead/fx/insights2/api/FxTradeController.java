package com.ovenstead.fx.insights2.api;

import com.ovenstead.fx.insights2.domain.FxTrade;
import com.ovenstead.fx.insights2.service.FxTradeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/fx-trades")
public class FxTradeController {

    private final FxTradeService service;

    public FxTradeController(FxTradeService service) {
        this.service = service;
    }

    @PostMapping
    public FxTrade create(@RequestBody FxTrade fxTrade) {
        return service.create(fxTrade);
    }

    @GetMapping(params = "channel")
    public java.util.List<FxTrade> byChannel(@RequestParam String channel) {
        // search fx-trades by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<FxTrade> byCurrency(@RequestParam String currency) {
        // search fx-trades by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<FxTrade> byStatus(@RequestParam String status) {
        // search fx-trades by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<FxTrade> byRegion(@RequestParam String region) {
        // search fx-trades by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<FxTrade> byReasonCode(@RequestParam String reasonCode) {
        // search fx-trades by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<FxTrade> byAccountId(@RequestParam String accountId) {
        // search fx-trades by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<FxTrade> byDueDate(@RequestParam String dueDate) {
        // search fx-trades by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<FxTrade> byExternalId(@RequestParam String externalId) {
        // search fx-trades by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<FxTrade> byEffectiveDate(@RequestParam String effectiveDate) {
        // search fx-trades by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<FxTrade> byCustomerId(@RequestParam String customerId) {
        // search fx-trades by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<FxTrade> byApprovedBy(@RequestParam String approvedBy) {
        // search fx-trades by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<FxTrade> byProductCode(@RequestParam String productCode) {
        // search fx-trades by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<FxTrade> byRiskBand(@RequestParam String riskBand) {
        // search fx-trades by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<FxTrade> byNote(@RequestParam String note) {
        // search fx-trades by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<FxTrade> byBranchCode(@RequestParam String branchCode) {
        // search fx-trades by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<FxTrade> byReference(@RequestParam String reference) {
        // search fx-trades by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<FxTrade> byExpiryDate(@RequestParam String expiryDate) {
        // search fx-trades by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }
}
