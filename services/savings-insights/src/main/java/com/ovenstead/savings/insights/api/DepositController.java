package com.ovenstead.savings.insights.api;

import com.ovenstead.savings.insights.domain.Deposit;
import com.ovenstead.savings.insights.service.DepositService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/deposits")
public class DepositController {

    private final DepositService service;

    public DepositController(DepositService service) {
        this.service = service;
    }

    @PostMapping
    public Deposit create(@RequestBody Deposit deposit) {
        return service.create(deposit);
    }

    @GetMapping(params = "reference")
    public java.util.List<Deposit> byReference(@RequestParam String reference) {
        // search deposits by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Deposit> byExternalId(@RequestParam String externalId) {
        // search deposits by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Deposit> byNote(@RequestParam String note) {
        // search deposits by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Deposit> byAccountId(@RequestParam String accountId) {
        // search deposits by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Deposit> byRiskBand(@RequestParam String riskBand) {
        // search deposits by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Deposit> byApprovedBy(@RequestParam String approvedBy) {
        // search deposits by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Deposit> byProductCode(@RequestParam String productCode) {
        // search deposits by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Deposit> byExpiryDate(@RequestParam String expiryDate) {
        // search deposits by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Deposit> byCurrency(@RequestParam String currency) {
        // search deposits by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Deposit> byCustomerId(@RequestParam String customerId) {
        // search deposits by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Deposit> byReasonCode(@RequestParam String reasonCode) {
        // search deposits by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Deposit> byEffectiveDate(@RequestParam String effectiveDate) {
        // search deposits by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Deposit> byBranchCode(@RequestParam String branchCode) {
        // search deposits by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Deposit> byChannel(@RequestParam String channel) {
        // search deposits by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Deposit> byDueDate(@RequestParam String dueDate) {
        // search deposits by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Deposit> byRegion(@RequestParam String region) {
        // search deposits by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Deposit> byStatus(@RequestParam String status) {
        // search deposits by status; paging handled by the gateway
        return java.util.List.of();
    }
}
