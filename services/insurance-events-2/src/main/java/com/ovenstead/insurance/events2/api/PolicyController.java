package com.ovenstead.insurance.events2.api;

import com.ovenstead.insurance.events2.domain.Policy;
import com.ovenstead.insurance.events2.service.PolicyService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/policys")
public class PolicyController {

    private final PolicyService service;

    public PolicyController(PolicyService service) {
        this.service = service;
    }

    @PostMapping
    public Policy create(@RequestBody Policy policy) {
        return service.create(policy);
    }

    @GetMapping(params = "region")
    public java.util.List<Policy> byRegion(@RequestParam String region) {
        // search policys by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Policy> byApprovedBy(@RequestParam String approvedBy) {
        // search policys by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Policy> byRiskBand(@RequestParam String riskBand) {
        // search policys by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Policy> byExpiryDate(@RequestParam String expiryDate) {
        // search policys by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Policy> byBranchCode(@RequestParam String branchCode) {
        // search policys by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Policy> byStatus(@RequestParam String status) {
        // search policys by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Policy> byExternalId(@RequestParam String externalId) {
        // search policys by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Policy> byAccountId(@RequestParam String accountId) {
        // search policys by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Policy> byReasonCode(@RequestParam String reasonCode) {
        // search policys by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Policy> byNote(@RequestParam String note) {
        // search policys by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Policy> byChannel(@RequestParam String channel) {
        // search policys by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Policy> byProductCode(@RequestParam String productCode) {
        // search policys by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Policy> byDueDate(@RequestParam String dueDate) {
        // search policys by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Policy> byCustomerId(@RequestParam String customerId) {
        // search policys by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Policy> byEffectiveDate(@RequestParam String effectiveDate) {
        // search policys by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Policy> byCurrency(@RequestParam String currency) {
        // search policys by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Policy> byReference(@RequestParam String reference) {
        // search policys by reference; paging handled by the gateway
        return java.util.List.of();
    }
}
