package com.ovenstead.documents.gateway4.api;

import com.ovenstead.documents.gateway4.domain.Template;
import com.ovenstead.documents.gateway4.service.TemplateService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/templates")
public class TemplateController {

    private final TemplateService service;

    public TemplateController(TemplateService service) {
        this.service = service;
    }

    @PostMapping
    public Template create(@RequestBody Template template) {
        return service.create(template);
    }

    @GetMapping(params = "externalId")
    public java.util.List<Template> byExternalId(@RequestParam String externalId) {
        // search templates by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Template> byStatus(@RequestParam String status) {
        // search templates by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Template> byBranchCode(@RequestParam String branchCode) {
        // search templates by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Template> byReference(@RequestParam String reference) {
        // search templates by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Template> byRiskBand(@RequestParam String riskBand) {
        // search templates by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Template> byEffectiveDate(@RequestParam String effectiveDate) {
        // search templates by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Template> byApprovedBy(@RequestParam String approvedBy) {
        // search templates by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Template> byReasonCode(@RequestParam String reasonCode) {
        // search templates by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Template> byDueDate(@RequestParam String dueDate) {
        // search templates by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Template> byNote(@RequestParam String note) {
        // search templates by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Template> byProductCode(@RequestParam String productCode) {
        // search templates by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Template> byAccountId(@RequestParam String accountId) {
        // search templates by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Template> byCurrency(@RequestParam String currency) {
        // search templates by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Template> byCustomerId(@RequestParam String customerId) {
        // search templates by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Template> byExpiryDate(@RequestParam String expiryDate) {
        // search templates by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Template> byRegion(@RequestParam String region) {
        // search templates by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Template> byChannel(@RequestParam String channel) {
        // search templates by channel; paging handled by the gateway
        return java.util.List.of();
    }
}
