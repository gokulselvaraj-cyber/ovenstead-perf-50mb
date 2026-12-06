package com.ovenstead.reconciliation.insights2.api;

import com.ovenstead.reconciliation.insights2.domain.ControlTotal;
import com.ovenstead.reconciliation.insights2.service.ControlTotalService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/control-totals")
public class ControlTotalController {

    private final ControlTotalService service;

    public ControlTotalController(ControlTotalService service) {
        this.service = service;
    }

    @PostMapping
    public ControlTotal create(@RequestBody ControlTotal controlTotal) {
        return service.create(controlTotal);
    }

    @GetMapping(params = "reference")
    public java.util.List<ControlTotal> byReference(@RequestParam String reference) {
        // search control-totals by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<ControlTotal> byCustomerId(@RequestParam String customerId) {
        // search control-totals by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<ControlTotal> byRegion(@RequestParam String region) {
        // search control-totals by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<ControlTotal> byCurrency(@RequestParam String currency) {
        // search control-totals by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<ControlTotal> byDueDate(@RequestParam String dueDate) {
        // search control-totals by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<ControlTotal> byExternalId(@RequestParam String externalId) {
        // search control-totals by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<ControlTotal> byExpiryDate(@RequestParam String expiryDate) {
        // search control-totals by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<ControlTotal> byRiskBand(@RequestParam String riskBand) {
        // search control-totals by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<ControlTotal> byReasonCode(@RequestParam String reasonCode) {
        // search control-totals by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<ControlTotal> byBranchCode(@RequestParam String branchCode) {
        // search control-totals by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<ControlTotal> byEffectiveDate(@RequestParam String effectiveDate) {
        // search control-totals by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<ControlTotal> byStatus(@RequestParam String status) {
        // search control-totals by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<ControlTotal> byApprovedBy(@RequestParam String approvedBy) {
        // search control-totals by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<ControlTotal> byAccountId(@RequestParam String accountId) {
        // search control-totals by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<ControlTotal> byChannel(@RequestParam String channel) {
        // search control-totals by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<ControlTotal> byNote(@RequestParam String note) {
        // search control-totals by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<ControlTotal> byProductCode(@RequestParam String productCode) {
        // search control-totals by productCode; paging handled by the gateway
        return java.util.List.of();
    }
}
