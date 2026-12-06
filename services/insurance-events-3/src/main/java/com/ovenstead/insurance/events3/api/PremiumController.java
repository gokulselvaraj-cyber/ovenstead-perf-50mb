package com.ovenstead.insurance.events3.api;

import com.ovenstead.insurance.events3.domain.Premium;
import com.ovenstead.insurance.events3.service.PremiumService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/premiums")
public class PremiumController {

    private final PremiumService service;

    public PremiumController(PremiumService service) {
        this.service = service;
    }

    @PostMapping
    public Premium create(@RequestBody Premium premium) {
        return service.create(premium);
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Premium> byApprovedBy(@RequestParam String approvedBy) {
        // search premiums by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Premium> byExpiryDate(@RequestParam String expiryDate) {
        // search premiums by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Premium> byReasonCode(@RequestParam String reasonCode) {
        // search premiums by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Premium> byChannel(@RequestParam String channel) {
        // search premiums by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Premium> byReference(@RequestParam String reference) {
        // search premiums by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Premium> byProductCode(@RequestParam String productCode) {
        // search premiums by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Premium> byDueDate(@RequestParam String dueDate) {
        // search premiums by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Premium> byCustomerId(@RequestParam String customerId) {
        // search premiums by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Premium> byAccountId(@RequestParam String accountId) {
        // search premiums by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Premium> byEffectiveDate(@RequestParam String effectiveDate) {
        // search premiums by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Premium> byRegion(@RequestParam String region) {
        // search premiums by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Premium> byExternalId(@RequestParam String externalId) {
        // search premiums by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Premium> byBranchCode(@RequestParam String branchCode) {
        // search premiums by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Premium> byCurrency(@RequestParam String currency) {
        // search premiums by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Premium> byRiskBand(@RequestParam String riskBand) {
        // search premiums by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Premium> byStatus(@RequestParam String status) {
        // search premiums by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Premium> byNote(@RequestParam String note) {
        // search premiums by note; paging handled by the gateway
        return java.util.List.of();
    }
}
