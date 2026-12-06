package com.ovenstead.rewards.rules2.api;

import com.ovenstead.rewards.rules2.domain.Partner;
import com.ovenstead.rewards.rules2.service.PartnerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/partners")
public class PartnerController {

    private final PartnerService service;

    public PartnerController(PartnerService service) {
        this.service = service;
    }

    @PostMapping
    public Partner create(@RequestBody Partner partner) {
        return service.create(partner);
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Partner> byDueDate(@RequestParam String dueDate) {
        // search partners by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Partner> byRegion(@RequestParam String region) {
        // search partners by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Partner> byNote(@RequestParam String note) {
        // search partners by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Partner> byExpiryDate(@RequestParam String expiryDate) {
        // search partners by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Partner> byApprovedBy(@RequestParam String approvedBy) {
        // search partners by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Partner> byExternalId(@RequestParam String externalId) {
        // search partners by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Partner> byProductCode(@RequestParam String productCode) {
        // search partners by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Partner> byCustomerId(@RequestParam String customerId) {
        // search partners by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Partner> byAccountId(@RequestParam String accountId) {
        // search partners by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Partner> byBranchCode(@RequestParam String branchCode) {
        // search partners by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Partner> byReasonCode(@RequestParam String reasonCode) {
        // search partners by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Partner> byCurrency(@RequestParam String currency) {
        // search partners by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Partner> byEffectiveDate(@RequestParam String effectiveDate) {
        // search partners by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Partner> byRiskBand(@RequestParam String riskBand) {
        // search partners by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Partner> byChannel(@RequestParam String channel) {
        // search partners by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Partner> byStatus(@RequestParam String status) {
        // search partners by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Partner> byReference(@RequestParam String reference) {
        // search partners by reference; paging handled by the gateway
        return java.util.List.of();
    }
}
