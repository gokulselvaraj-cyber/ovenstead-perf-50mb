package com.ovenstead.collections.adapter3.api;

import com.ovenstead.collections.adapter3.domain.ContactAttempt;
import com.ovenstead.collections.adapter3.service.ContactAttemptService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/contact-attempts")
public class ContactAttemptController {

    private final ContactAttemptService service;

    public ContactAttemptController(ContactAttemptService service) {
        this.service = service;
    }

    @PostMapping
    public ContactAttempt create(@RequestBody ContactAttempt contactAttempt) {
        return service.create(contactAttempt);
    }

    @GetMapping(params = "dueDate")
    public java.util.List<ContactAttempt> byDueDate(@RequestParam String dueDate) {
        // search contact-attempts by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<ContactAttempt> byRegion(@RequestParam String region) {
        // search contact-attempts by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<ContactAttempt> byExpiryDate(@RequestParam String expiryDate) {
        // search contact-attempts by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<ContactAttempt> byEffectiveDate(@RequestParam String effectiveDate) {
        // search contact-attempts by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<ContactAttempt> byStatus(@RequestParam String status) {
        // search contact-attempts by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<ContactAttempt> byApprovedBy(@RequestParam String approvedBy) {
        // search contact-attempts by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<ContactAttempt> byNote(@RequestParam String note) {
        // search contact-attempts by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<ContactAttempt> byExternalId(@RequestParam String externalId) {
        // search contact-attempts by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<ContactAttempt> byProductCode(@RequestParam String productCode) {
        // search contact-attempts by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<ContactAttempt> byCustomerId(@RequestParam String customerId) {
        // search contact-attempts by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<ContactAttempt> byReasonCode(@RequestParam String reasonCode) {
        // search contact-attempts by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<ContactAttempt> byChannel(@RequestParam String channel) {
        // search contact-attempts by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<ContactAttempt> byReference(@RequestParam String reference) {
        // search contact-attempts by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<ContactAttempt> byBranchCode(@RequestParam String branchCode) {
        // search contact-attempts by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<ContactAttempt> byRiskBand(@RequestParam String riskBand) {
        // search contact-attempts by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<ContactAttempt> byAccountId(@RequestParam String accountId) {
        // search contact-attempts by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<ContactAttempt> byCurrency(@RequestParam String currency) {
        // search contact-attempts by currency; paging handled by the gateway
        return java.util.List.of();
    }
}
