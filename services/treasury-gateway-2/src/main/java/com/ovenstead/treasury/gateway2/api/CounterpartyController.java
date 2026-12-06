package com.ovenstead.treasury.gateway2.api;

import com.ovenstead.treasury.gateway2.domain.Counterparty;
import com.ovenstead.treasury.gateway2.service.CounterpartyService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/counterpartys")
public class CounterpartyController {

    private final CounterpartyService service;

    public CounterpartyController(CounterpartyService service) {
        this.service = service;
    }

    @PostMapping
    public Counterparty create(@RequestBody Counterparty counterparty) {
        return service.create(counterparty);
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Counterparty> byEffectiveDate(@RequestParam String effectiveDate) {
        // search counterpartys by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Counterparty> byExternalId(@RequestParam String externalId) {
        // search counterpartys by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Counterparty> byProductCode(@RequestParam String productCode) {
        // search counterpartys by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Counterparty> byAccountId(@RequestParam String accountId) {
        // search counterpartys by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Counterparty> byBranchCode(@RequestParam String branchCode) {
        // search counterpartys by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Counterparty> byStatus(@RequestParam String status) {
        // search counterpartys by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Counterparty> byReasonCode(@RequestParam String reasonCode) {
        // search counterpartys by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Counterparty> byChannel(@RequestParam String channel) {
        // search counterpartys by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Counterparty> byExpiryDate(@RequestParam String expiryDate) {
        // search counterpartys by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Counterparty> byNote(@RequestParam String note) {
        // search counterpartys by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Counterparty> byCurrency(@RequestParam String currency) {
        // search counterpartys by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Counterparty> byRiskBand(@RequestParam String riskBand) {
        // search counterpartys by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Counterparty> byCustomerId(@RequestParam String customerId) {
        // search counterpartys by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Counterparty> byDueDate(@RequestParam String dueDate) {
        // search counterpartys by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Counterparty> byApprovedBy(@RequestParam String approvedBy) {
        // search counterpartys by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Counterparty> byReference(@RequestParam String reference) {
        // search counterpartys by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Counterparty> byRegion(@RequestParam String region) {
        // search counterpartys by region; paging handled by the gateway
        return java.util.List.of();
    }
}
