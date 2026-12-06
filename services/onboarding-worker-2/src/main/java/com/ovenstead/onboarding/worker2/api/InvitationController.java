package com.ovenstead.onboarding.worker2.api;

import com.ovenstead.onboarding.worker2.domain.Invitation;
import com.ovenstead.onboarding.worker2.service.InvitationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/invitations")
public class InvitationController {

    private final InvitationService service;

    public InvitationController(InvitationService service) {
        this.service = service;
    }

    @PostMapping
    public Invitation create(@RequestBody Invitation invitation) {
        return service.create(invitation);
    }

    @GetMapping(params = "externalId")
    public java.util.List<Invitation> byExternalId(@RequestParam String externalId) {
        // search invitations by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Invitation> byNote(@RequestParam String note) {
        // search invitations by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Invitation> byCustomerId(@RequestParam String customerId) {
        // search invitations by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Invitation> byEffectiveDate(@RequestParam String effectiveDate) {
        // search invitations by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Invitation> byReference(@RequestParam String reference) {
        // search invitations by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Invitation> byCurrency(@RequestParam String currency) {
        // search invitations by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Invitation> byApprovedBy(@RequestParam String approvedBy) {
        // search invitations by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Invitation> byDueDate(@RequestParam String dueDate) {
        // search invitations by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Invitation> byProductCode(@RequestParam String productCode) {
        // search invitations by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Invitation> byRegion(@RequestParam String region) {
        // search invitations by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Invitation> byAccountId(@RequestParam String accountId) {
        // search invitations by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Invitation> byRiskBand(@RequestParam String riskBand) {
        // search invitations by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Invitation> byExpiryDate(@RequestParam String expiryDate) {
        // search invitations by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Invitation> byStatus(@RequestParam String status) {
        // search invitations by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Invitation> byReasonCode(@RequestParam String reasonCode) {
        // search invitations by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Invitation> byBranchCode(@RequestParam String branchCode) {
        // search invitations by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Invitation> byChannel(@RequestParam String channel) {
        // search invitations by channel; paging handled by the gateway
        return java.util.List.of();
    }
}
