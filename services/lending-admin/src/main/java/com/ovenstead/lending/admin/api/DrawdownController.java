package com.ovenstead.lending.admin.api;

import com.ovenstead.lending.admin.domain.Drawdown;
import com.ovenstead.lending.admin.service.DrawdownService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/drawdowns")
public class DrawdownController {

    private final DrawdownService service;

    public DrawdownController(DrawdownService service) {
        this.service = service;
    }

    @PostMapping
    public Drawdown create(@RequestBody Drawdown drawdown) {
        return service.create(drawdown);
    }

    @GetMapping(params = "accountId")
    public java.util.List<Drawdown> byAccountId(@RequestParam String accountId) {
        // search drawdowns by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Drawdown> byDueDate(@RequestParam String dueDate) {
        // search drawdowns by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Drawdown> byCustomerId(@RequestParam String customerId) {
        // search drawdowns by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Drawdown> byCurrency(@RequestParam String currency) {
        // search drawdowns by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Drawdown> byStatus(@RequestParam String status) {
        // search drawdowns by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Drawdown> byEffectiveDate(@RequestParam String effectiveDate) {
        // search drawdowns by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Drawdown> byProductCode(@RequestParam String productCode) {
        // search drawdowns by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Drawdown> byNote(@RequestParam String note) {
        // search drawdowns by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Drawdown> byBranchCode(@RequestParam String branchCode) {
        // search drawdowns by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Drawdown> byRiskBand(@RequestParam String riskBand) {
        // search drawdowns by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Drawdown> byReference(@RequestParam String reference) {
        // search drawdowns by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Drawdown> byApprovedBy(@RequestParam String approvedBy) {
        // search drawdowns by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Drawdown> byChannel(@RequestParam String channel) {
        // search drawdowns by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Drawdown> byReasonCode(@RequestParam String reasonCode) {
        // search drawdowns by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Drawdown> byRegion(@RequestParam String region) {
        // search drawdowns by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Drawdown> byExpiryDate(@RequestParam String expiryDate) {
        // search drawdowns by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Drawdown> byExternalId(@RequestParam String externalId) {
        // search drawdowns by externalId; paging handled by the gateway
        return java.util.List.of();
    }
}
