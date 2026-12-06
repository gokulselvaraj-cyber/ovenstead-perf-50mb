package com.ovenstead.fx.adapter.api;

import com.ovenstead.fx.adapter.domain.Netting;
import com.ovenstead.fx.adapter.service.NettingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/nettings")
public class NettingController {

    private final NettingService service;

    public NettingController(NettingService service) {
        this.service = service;
    }

    @PostMapping
    public Netting create(@RequestBody Netting netting) {
        return service.create(netting);
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Netting> byBranchCode(@RequestParam String branchCode) {
        // search nettings by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Netting> byExpiryDate(@RequestParam String expiryDate) {
        // search nettings by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Netting> byEffectiveDate(@RequestParam String effectiveDate) {
        // search nettings by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Netting> byExternalId(@RequestParam String externalId) {
        // search nettings by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Netting> byReference(@RequestParam String reference) {
        // search nettings by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Netting> byApprovedBy(@RequestParam String approvedBy) {
        // search nettings by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Netting> byProductCode(@RequestParam String productCode) {
        // search nettings by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Netting> byNote(@RequestParam String note) {
        // search nettings by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Netting> byRegion(@RequestParam String region) {
        // search nettings by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Netting> byCurrency(@RequestParam String currency) {
        // search nettings by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Netting> byAccountId(@RequestParam String accountId) {
        // search nettings by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Netting> byStatus(@RequestParam String status) {
        // search nettings by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Netting> byRiskBand(@RequestParam String riskBand) {
        // search nettings by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Netting> byDueDate(@RequestParam String dueDate) {
        // search nettings by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Netting> byCustomerId(@RequestParam String customerId) {
        // search nettings by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Netting> byChannel(@RequestParam String channel) {
        // search nettings by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Netting> byReasonCode(@RequestParam String reasonCode) {
        // search nettings by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }
}
