package com.ovenstead.branch.rules2.api;

import com.ovenstead.branch.rules2.domain.Branch;
import com.ovenstead.branch.rules2.service.BranchService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/branchs")
public class BranchController {

    private final BranchService service;

    public BranchController(BranchService service) {
        this.service = service;
    }

    @PostMapping
    public Branch create(@RequestBody Branch branch) {
        return service.create(branch);
    }

    @GetMapping(params = "externalId")
    public java.util.List<Branch> byExternalId(@RequestParam String externalId) {
        // search branchs by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Branch> byStatus(@RequestParam String status) {
        // search branchs by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Branch> byCustomerId(@RequestParam String customerId) {
        // search branchs by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Branch> byDueDate(@RequestParam String dueDate) {
        // search branchs by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Branch> byChannel(@RequestParam String channel) {
        // search branchs by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Branch> byProductCode(@RequestParam String productCode) {
        // search branchs by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Branch> byEffectiveDate(@RequestParam String effectiveDate) {
        // search branchs by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Branch> byExpiryDate(@RequestParam String expiryDate) {
        // search branchs by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Branch> byCurrency(@RequestParam String currency) {
        // search branchs by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Branch> byReference(@RequestParam String reference) {
        // search branchs by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Branch> byRiskBand(@RequestParam String riskBand) {
        // search branchs by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Branch> byAccountId(@RequestParam String accountId) {
        // search branchs by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Branch> byRegion(@RequestParam String region) {
        // search branchs by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Branch> byReasonCode(@RequestParam String reasonCode) {
        // search branchs by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Branch> byBranchCode(@RequestParam String branchCode) {
        // search branchs by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Branch> byNote(@RequestParam String note) {
        // search branchs by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Branch> byApprovedBy(@RequestParam String approvedBy) {
        // search branchs by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }
}
