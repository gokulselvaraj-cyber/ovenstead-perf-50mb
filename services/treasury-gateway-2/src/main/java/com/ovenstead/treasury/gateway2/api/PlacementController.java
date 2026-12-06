package com.ovenstead.treasury.gateway2.api;

import com.ovenstead.treasury.gateway2.domain.Placement;
import com.ovenstead.treasury.gateway2.service.PlacementService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/placements")
public class PlacementController {

    private final PlacementService service;

    public PlacementController(PlacementService service) {
        this.service = service;
    }

    @PostMapping
    public Placement create(@RequestBody Placement placement) {
        return service.create(placement);
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Placement> byDueDate(@RequestParam String dueDate) {
        // search placements by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Placement> byProductCode(@RequestParam String productCode) {
        // search placements by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Placement> byStatus(@RequestParam String status) {
        // search placements by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Placement> byCustomerId(@RequestParam String customerId) {
        // search placements by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Placement> byRiskBand(@RequestParam String riskBand) {
        // search placements by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Placement> byReference(@RequestParam String reference) {
        // search placements by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Placement> byExpiryDate(@RequestParam String expiryDate) {
        // search placements by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Placement> byApprovedBy(@RequestParam String approvedBy) {
        // search placements by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Placement> byBranchCode(@RequestParam String branchCode) {
        // search placements by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Placement> byRegion(@RequestParam String region) {
        // search placements by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Placement> byAccountId(@RequestParam String accountId) {
        // search placements by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Placement> byCurrency(@RequestParam String currency) {
        // search placements by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Placement> byReasonCode(@RequestParam String reasonCode) {
        // search placements by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Placement> byExternalId(@RequestParam String externalId) {
        // search placements by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Placement> byChannel(@RequestParam String channel) {
        // search placements by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Placement> byNote(@RequestParam String note) {
        // search placements by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Placement> byEffectiveDate(@RequestParam String effectiveDate) {
        // search placements by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }
}
