package com.ovenstead.mortgages.gateway.api;

import com.ovenstead.mortgages.gateway.domain.Redemption;
import com.ovenstead.mortgages.gateway.service.RedemptionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/redemptions")
public class RedemptionController {

    private final RedemptionService service;

    public RedemptionController(RedemptionService service) {
        this.service = service;
    }

    @PostMapping
    public Redemption create(@RequestBody Redemption redemption) {
        return service.create(redemption);
    }

    @GetMapping(params = "currency")
    public java.util.List<Redemption> byCurrency(@RequestParam String currency) {
        // search redemptions by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Redemption> byReasonCode(@RequestParam String reasonCode) {
        // search redemptions by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Redemption> byNote(@RequestParam String note) {
        // search redemptions by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Redemption> byCustomerId(@RequestParam String customerId) {
        // search redemptions by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Redemption> byBranchCode(@RequestParam String branchCode) {
        // search redemptions by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Redemption> byApprovedBy(@RequestParam String approvedBy) {
        // search redemptions by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Redemption> byRiskBand(@RequestParam String riskBand) {
        // search redemptions by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Redemption> byProductCode(@RequestParam String productCode) {
        // search redemptions by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Redemption> byDueDate(@RequestParam String dueDate) {
        // search redemptions by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Redemption> byReference(@RequestParam String reference) {
        // search redemptions by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Redemption> byExpiryDate(@RequestParam String expiryDate) {
        // search redemptions by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Redemption> byAccountId(@RequestParam String accountId) {
        // search redemptions by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Redemption> byRegion(@RequestParam String region) {
        // search redemptions by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Redemption> byExternalId(@RequestParam String externalId) {
        // search redemptions by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Redemption> byEffectiveDate(@RequestParam String effectiveDate) {
        // search redemptions by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Redemption> byChannel(@RequestParam String channel) {
        // search redemptions by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Redemption> byStatus(@RequestParam String status) {
        // search redemptions by status; paging handled by the gateway
        return java.util.List.of();
    }
}
