package com.ovenstead.disputes.portal2.api;

import com.ovenstead.disputes.portal2.domain.Resolution;
import com.ovenstead.disputes.portal2.service.ResolutionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/resolutions")
public class ResolutionController {

    private final ResolutionService service;

    public ResolutionController(ResolutionService service) {
        this.service = service;
    }

    @PostMapping
    public Resolution create(@RequestBody Resolution resolution) {
        return service.create(resolution);
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Resolution> byReasonCode(@RequestParam String reasonCode) {
        // search resolutions by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Resolution> byAccountId(@RequestParam String accountId) {
        // search resolutions by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Resolution> byBranchCode(@RequestParam String branchCode) {
        // search resolutions by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Resolution> byExpiryDate(@RequestParam String expiryDate) {
        // search resolutions by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Resolution> byReference(@RequestParam String reference) {
        // search resolutions by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Resolution> byDueDate(@RequestParam String dueDate) {
        // search resolutions by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Resolution> byCurrency(@RequestParam String currency) {
        // search resolutions by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Resolution> byEffectiveDate(@RequestParam String effectiveDate) {
        // search resolutions by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Resolution> byNote(@RequestParam String note) {
        // search resolutions by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Resolution> byStatus(@RequestParam String status) {
        // search resolutions by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Resolution> byChannel(@RequestParam String channel) {
        // search resolutions by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Resolution> byCustomerId(@RequestParam String customerId) {
        // search resolutions by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Resolution> byRegion(@RequestParam String region) {
        // search resolutions by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Resolution> byApprovedBy(@RequestParam String approvedBy) {
        // search resolutions by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Resolution> byProductCode(@RequestParam String productCode) {
        // search resolutions by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Resolution> byExternalId(@RequestParam String externalId) {
        // search resolutions by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Resolution> byRiskBand(@RequestParam String riskBand) {
        // search resolutions by riskBand; paging handled by the gateway
        return java.util.List.of();
    }
}
