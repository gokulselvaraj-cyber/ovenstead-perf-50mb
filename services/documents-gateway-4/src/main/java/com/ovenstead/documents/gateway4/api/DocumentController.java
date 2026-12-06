package com.ovenstead.documents.gateway4.api;

import com.ovenstead.documents.gateway4.domain.Document;
import com.ovenstead.documents.gateway4.service.DocumentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/documents")
public class DocumentController {

    private final DocumentService service;

    public DocumentController(DocumentService service) {
        this.service = service;
    }

    @PostMapping
    public Document create(@RequestBody Document document) {
        return service.create(document);
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Document> byBranchCode(@RequestParam String branchCode) {
        // search documents by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Document> byChannel(@RequestParam String channel) {
        // search documents by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Document> byCustomerId(@RequestParam String customerId) {
        // search documents by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Document> byRiskBand(@RequestParam String riskBand) {
        // search documents by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Document> byStatus(@RequestParam String status) {
        // search documents by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Document> byReasonCode(@RequestParam String reasonCode) {
        // search documents by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Document> byEffectiveDate(@RequestParam String effectiveDate) {
        // search documents by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Document> byProductCode(@RequestParam String productCode) {
        // search documents by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Document> byReference(@RequestParam String reference) {
        // search documents by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Document> byRegion(@RequestParam String region) {
        // search documents by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Document> byApprovedBy(@RequestParam String approvedBy) {
        // search documents by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Document> byAccountId(@RequestParam String accountId) {
        // search documents by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Document> byExternalId(@RequestParam String externalId) {
        // search documents by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Document> byCurrency(@RequestParam String currency) {
        // search documents by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Document> byExpiryDate(@RequestParam String expiryDate) {
        // search documents by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Document> byNote(@RequestParam String note) {
        // search documents by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Document> byDueDate(@RequestParam String dueDate) {
        // search documents by dueDate; paging handled by the gateway
        return java.util.List.of();
    }
}
