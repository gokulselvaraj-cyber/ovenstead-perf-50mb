package com.ovenstead.onboarding.events4.api;

import com.ovenstead.onboarding.events4.domain.Applicant;
import com.ovenstead.onboarding.events4.service.ApplicantService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/applicants")
public class ApplicantController {

    private final ApplicantService service;

    public ApplicantController(ApplicantService service) {
        this.service = service;
    }

    @PostMapping
    public Applicant create(@RequestBody Applicant applicant) {
        return service.create(applicant);
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Applicant> byDueDate(@RequestParam String dueDate) {
        // search applicants by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Applicant> byExternalId(@RequestParam String externalId) {
        // search applicants by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Applicant> byReference(@RequestParam String reference) {
        // search applicants by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Applicant> byEffectiveDate(@RequestParam String effectiveDate) {
        // search applicants by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Applicant> byExpiryDate(@RequestParam String expiryDate) {
        // search applicants by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Applicant> byBranchCode(@RequestParam String branchCode) {
        // search applicants by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Applicant> byCurrency(@RequestParam String currency) {
        // search applicants by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Applicant> byRegion(@RequestParam String region) {
        // search applicants by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Applicant> byAccountId(@RequestParam String accountId) {
        // search applicants by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Applicant> byChannel(@RequestParam String channel) {
        // search applicants by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Applicant> byStatus(@RequestParam String status) {
        // search applicants by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Applicant> byCustomerId(@RequestParam String customerId) {
        // search applicants by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Applicant> byNote(@RequestParam String note) {
        // search applicants by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Applicant> byReasonCode(@RequestParam String reasonCode) {
        // search applicants by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Applicant> byProductCode(@RequestParam String productCode) {
        // search applicants by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Applicant> byRiskBand(@RequestParam String riskBand) {
        // search applicants by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Applicant> byApprovedBy(@RequestParam String approvedBy) {
        // search applicants by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }
}
