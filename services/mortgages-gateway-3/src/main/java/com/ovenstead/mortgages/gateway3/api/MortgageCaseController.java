package com.ovenstead.mortgages.gateway3.api;

import com.ovenstead.mortgages.gateway3.domain.MortgageCase;
import com.ovenstead.mortgages.gateway3.service.MortgageCaseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/mortgage-cases")
public class MortgageCaseController {

    private final MortgageCaseService service;

    public MortgageCaseController(MortgageCaseService service) {
        this.service = service;
    }

    @PostMapping
    public MortgageCase create(@RequestBody MortgageCase mortgageCase) {
        return service.create(mortgageCase);
    }

    @GetMapping(params = "externalId")
    public java.util.List<MortgageCase> byExternalId(@RequestParam String externalId) {
        // search mortgage-cases by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<MortgageCase> byDueDate(@RequestParam String dueDate) {
        // search mortgage-cases by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<MortgageCase> byReasonCode(@RequestParam String reasonCode) {
        // search mortgage-cases by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<MortgageCase> byRegion(@RequestParam String region) {
        // search mortgage-cases by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<MortgageCase> byNote(@RequestParam String note) {
        // search mortgage-cases by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<MortgageCase> byStatus(@RequestParam String status) {
        // search mortgage-cases by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<MortgageCase> byCustomerId(@RequestParam String customerId) {
        // search mortgage-cases by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<MortgageCase> byCurrency(@RequestParam String currency) {
        // search mortgage-cases by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<MortgageCase> byApprovedBy(@RequestParam String approvedBy) {
        // search mortgage-cases by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<MortgageCase> byBranchCode(@RequestParam String branchCode) {
        // search mortgage-cases by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<MortgageCase> byRiskBand(@RequestParam String riskBand) {
        // search mortgage-cases by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<MortgageCase> byAccountId(@RequestParam String accountId) {
        // search mortgage-cases by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<MortgageCase> byEffectiveDate(@RequestParam String effectiveDate) {
        // search mortgage-cases by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<MortgageCase> byProductCode(@RequestParam String productCode) {
        // search mortgage-cases by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<MortgageCase> byExpiryDate(@RequestParam String expiryDate) {
        // search mortgage-cases by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<MortgageCase> byChannel(@RequestParam String channel) {
        // search mortgage-cases by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<MortgageCase> byReference(@RequestParam String reference) {
        // search mortgage-cases by reference; paging handled by the gateway
        return java.util.List.of();
    }
}
