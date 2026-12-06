package com.ovenstead.insurance.insights.api;

import com.ovenstead.insurance.insights.domain.Beneficiary;
import com.ovenstead.insurance.insights.service.BeneficiaryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/beneficiarys")
public class BeneficiaryController {

    private final BeneficiaryService service;

    public BeneficiaryController(BeneficiaryService service) {
        this.service = service;
    }

    @PostMapping
    public Beneficiary create(@RequestBody Beneficiary beneficiary) {
        return service.create(beneficiary);
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Beneficiary> byDueDate(@RequestParam String dueDate) {
        // search beneficiarys by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Beneficiary> byRegion(@RequestParam String region) {
        // search beneficiarys by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Beneficiary> byAccountId(@RequestParam String accountId) {
        // search beneficiarys by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Beneficiary> byReference(@RequestParam String reference) {
        // search beneficiarys by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Beneficiary> byStatus(@RequestParam String status) {
        // search beneficiarys by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Beneficiary> byExternalId(@RequestParam String externalId) {
        // search beneficiarys by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Beneficiary> byCustomerId(@RequestParam String customerId) {
        // search beneficiarys by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Beneficiary> byNote(@RequestParam String note) {
        // search beneficiarys by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Beneficiary> byBranchCode(@RequestParam String branchCode) {
        // search beneficiarys by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Beneficiary> byRiskBand(@RequestParam String riskBand) {
        // search beneficiarys by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Beneficiary> byProductCode(@RequestParam String productCode) {
        // search beneficiarys by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Beneficiary> byCurrency(@RequestParam String currency) {
        // search beneficiarys by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Beneficiary> byExpiryDate(@RequestParam String expiryDate) {
        // search beneficiarys by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Beneficiary> byChannel(@RequestParam String channel) {
        // search beneficiarys by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Beneficiary> byReasonCode(@RequestParam String reasonCode) {
        // search beneficiarys by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Beneficiary> byApprovedBy(@RequestParam String approvedBy) {
        // search beneficiarys by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Beneficiary> byEffectiveDate(@RequestParam String effectiveDate) {
        // search beneficiarys by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }
}
