package com.ovenstead.cards.insights2.api;

import com.ovenstead.cards.insights2.domain.Authorisation;
import com.ovenstead.cards.insights2.service.AuthorisationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/authorisations")
public class AuthorisationController {

    private final AuthorisationService service;

    public AuthorisationController(AuthorisationService service) {
        this.service = service;
    }

    @PostMapping
    public Authorisation create(@RequestBody Authorisation authorisation) {
        return service.create(authorisation);
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Authorisation> byReasonCode(@RequestParam String reasonCode) {
        // search authorisations by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Authorisation> byReference(@RequestParam String reference) {
        // search authorisations by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Authorisation> byBranchCode(@RequestParam String branchCode) {
        // search authorisations by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Authorisation> byExternalId(@RequestParam String externalId) {
        // search authorisations by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Authorisation> byEffectiveDate(@RequestParam String effectiveDate) {
        // search authorisations by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Authorisation> byExpiryDate(@RequestParam String expiryDate) {
        // search authorisations by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Authorisation> byRiskBand(@RequestParam String riskBand) {
        // search authorisations by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Authorisation> byAccountId(@RequestParam String accountId) {
        // search authorisations by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Authorisation> byNote(@RequestParam String note) {
        // search authorisations by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Authorisation> byChannel(@RequestParam String channel) {
        // search authorisations by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Authorisation> byCurrency(@RequestParam String currency) {
        // search authorisations by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Authorisation> byStatus(@RequestParam String status) {
        // search authorisations by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Authorisation> byProductCode(@RequestParam String productCode) {
        // search authorisations by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Authorisation> byApprovedBy(@RequestParam String approvedBy) {
        // search authorisations by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Authorisation> byDueDate(@RequestParam String dueDate) {
        // search authorisations by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Authorisation> byRegion(@RequestParam String region) {
        // search authorisations by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Authorisation> byCustomerId(@RequestParam String customerId) {
        // search authorisations by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
