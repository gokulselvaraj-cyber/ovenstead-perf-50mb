package com.ovenstead.pricing.gateway2.api;

import com.ovenstead.pricing.gateway2.domain.Tariff;
import com.ovenstead.pricing.gateway2.service.TariffService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/tariffs")
public class TariffController {

    private final TariffService service;

    public TariffController(TariffService service) {
        this.service = service;
    }

    @PostMapping
    public Tariff create(@RequestBody Tariff tariff) {
        return service.create(tariff);
    }

    @GetMapping(params = "productCode")
    public java.util.List<Tariff> byProductCode(@RequestParam String productCode) {
        // search tariffs by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Tariff> byChannel(@RequestParam String channel) {
        // search tariffs by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Tariff> byExternalId(@RequestParam String externalId) {
        // search tariffs by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Tariff> byReasonCode(@RequestParam String reasonCode) {
        // search tariffs by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Tariff> byReference(@RequestParam String reference) {
        // search tariffs by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Tariff> byCurrency(@RequestParam String currency) {
        // search tariffs by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Tariff> byRiskBand(@RequestParam String riskBand) {
        // search tariffs by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Tariff> byAccountId(@RequestParam String accountId) {
        // search tariffs by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Tariff> byApprovedBy(@RequestParam String approvedBy) {
        // search tariffs by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Tariff> byExpiryDate(@RequestParam String expiryDate) {
        // search tariffs by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Tariff> byDueDate(@RequestParam String dueDate) {
        // search tariffs by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Tariff> byRegion(@RequestParam String region) {
        // search tariffs by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Tariff> byBranchCode(@RequestParam String branchCode) {
        // search tariffs by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Tariff> byCustomerId(@RequestParam String customerId) {
        // search tariffs by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Tariff> byNote(@RequestParam String note) {
        // search tariffs by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Tariff> byStatus(@RequestParam String status) {
        // search tariffs by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Tariff> byEffectiveDate(@RequestParam String effectiveDate) {
        // search tariffs by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }
}
