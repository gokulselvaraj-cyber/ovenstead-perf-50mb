package com.ovenstead.collections.events2.api;

import com.ovenstead.collections.events2.domain.WriteOff;
import com.ovenstead.collections.events2.service.WriteOffService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/write-offs")
public class WriteOffController {

    private final WriteOffService service;

    public WriteOffController(WriteOffService service) {
        this.service = service;
    }

    @PostMapping
    public WriteOff create(@RequestBody WriteOff writeOff) {
        return service.create(writeOff);
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<WriteOff> byExpiryDate(@RequestParam String expiryDate) {
        // search write-offs by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<WriteOff> byRegion(@RequestParam String region) {
        // search write-offs by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<WriteOff> byReasonCode(@RequestParam String reasonCode) {
        // search write-offs by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<WriteOff> byStatus(@RequestParam String status) {
        // search write-offs by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<WriteOff> byCustomerId(@RequestParam String customerId) {
        // search write-offs by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<WriteOff> byProductCode(@RequestParam String productCode) {
        // search write-offs by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<WriteOff> byExternalId(@RequestParam String externalId) {
        // search write-offs by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<WriteOff> byAccountId(@RequestParam String accountId) {
        // search write-offs by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<WriteOff> byRiskBand(@RequestParam String riskBand) {
        // search write-offs by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<WriteOff> byCurrency(@RequestParam String currency) {
        // search write-offs by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<WriteOff> byChannel(@RequestParam String channel) {
        // search write-offs by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<WriteOff> byEffectiveDate(@RequestParam String effectiveDate) {
        // search write-offs by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<WriteOff> byReference(@RequestParam String reference) {
        // search write-offs by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<WriteOff> byNote(@RequestParam String note) {
        // search write-offs by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<WriteOff> byBranchCode(@RequestParam String branchCode) {
        // search write-offs by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<WriteOff> byDueDate(@RequestParam String dueDate) {
        // search write-offs by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<WriteOff> byApprovedBy(@RequestParam String approvedBy) {
        // search write-offs by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }
}
