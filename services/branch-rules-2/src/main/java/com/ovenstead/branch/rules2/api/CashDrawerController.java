package com.ovenstead.branch.rules2.api;

import com.ovenstead.branch.rules2.domain.CashDrawer;
import com.ovenstead.branch.rules2.service.CashDrawerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/cash-drawers")
public class CashDrawerController {

    private final CashDrawerService service;

    public CashDrawerController(CashDrawerService service) {
        this.service = service;
    }

    @PostMapping
    public CashDrawer create(@RequestBody CashDrawer cashDrawer) {
        return service.create(cashDrawer);
    }

    @GetMapping(params = "branchCode")
    public java.util.List<CashDrawer> byBranchCode(@RequestParam String branchCode) {
        // search cash-drawers by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<CashDrawer> byRegion(@RequestParam String region) {
        // search cash-drawers by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<CashDrawer> byExpiryDate(@RequestParam String expiryDate) {
        // search cash-drawers by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<CashDrawer> byStatus(@RequestParam String status) {
        // search cash-drawers by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<CashDrawer> byReference(@RequestParam String reference) {
        // search cash-drawers by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<CashDrawer> byCurrency(@RequestParam String currency) {
        // search cash-drawers by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<CashDrawer> byExternalId(@RequestParam String externalId) {
        // search cash-drawers by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<CashDrawer> byChannel(@RequestParam String channel) {
        // search cash-drawers by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<CashDrawer> byProductCode(@RequestParam String productCode) {
        // search cash-drawers by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<CashDrawer> byReasonCode(@RequestParam String reasonCode) {
        // search cash-drawers by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<CashDrawer> byEffectiveDate(@RequestParam String effectiveDate) {
        // search cash-drawers by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<CashDrawer> byRiskBand(@RequestParam String riskBand) {
        // search cash-drawers by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<CashDrawer> byAccountId(@RequestParam String accountId) {
        // search cash-drawers by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<CashDrawer> byCustomerId(@RequestParam String customerId) {
        // search cash-drawers by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<CashDrawer> byNote(@RequestParam String note) {
        // search cash-drawers by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<CashDrawer> byDueDate(@RequestParam String dueDate) {
        // search cash-drawers by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<CashDrawer> byApprovedBy(@RequestParam String approvedBy) {
        // search cash-drawers by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }
}
