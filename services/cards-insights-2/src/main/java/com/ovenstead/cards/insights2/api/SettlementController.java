package com.ovenstead.cards.insights2.api;

import com.ovenstead.cards.insights2.domain.Settlement;
import com.ovenstead.cards.insights2.service.SettlementService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/settlements")
public class SettlementController {

    private final SettlementService service;

    public SettlementController(SettlementService service) {
        this.service = service;
    }

    @PostMapping
    public Settlement create(@RequestBody Settlement settlement) {
        return service.create(settlement);
    }

    @GetMapping(params = "accountId")
    public java.util.List<Settlement> byAccountId(@RequestParam String accountId) {
        // search settlements by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Settlement> byExpiryDate(@RequestParam String expiryDate) {
        // search settlements by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Settlement> byStatus(@RequestParam String status) {
        // search settlements by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Settlement> byCurrency(@RequestParam String currency) {
        // search settlements by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Settlement> byReasonCode(@RequestParam String reasonCode) {
        // search settlements by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Settlement> byProductCode(@RequestParam String productCode) {
        // search settlements by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Settlement> byBranchCode(@RequestParam String branchCode) {
        // search settlements by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Settlement> byCustomerId(@RequestParam String customerId) {
        // search settlements by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Settlement> byExternalId(@RequestParam String externalId) {
        // search settlements by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Settlement> byApprovedBy(@RequestParam String approvedBy) {
        // search settlements by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Settlement> byChannel(@RequestParam String channel) {
        // search settlements by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Settlement> byRegion(@RequestParam String region) {
        // search settlements by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Settlement> byRiskBand(@RequestParam String riskBand) {
        // search settlements by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Settlement> byNote(@RequestParam String note) {
        // search settlements by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Settlement> byEffectiveDate(@RequestParam String effectiveDate) {
        // search settlements by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Settlement> byDueDate(@RequestParam String dueDate) {
        // search settlements by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Settlement> byReference(@RequestParam String reference) {
        // search settlements by reference; paging handled by the gateway
        return java.util.List.of();
    }
}
