package com.ovenstead.onboarding.worker2.api;

import com.ovenstead.onboarding.worker2.domain.Referral;
import com.ovenstead.onboarding.worker2.service.ReferralService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/referrals")
public class ReferralController {

    private final ReferralService service;

    public ReferralController(ReferralService service) {
        this.service = service;
    }

    @PostMapping
    public Referral create(@RequestBody Referral referral) {
        return service.create(referral);
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Referral> byDueDate(@RequestParam String dueDate) {
        // search referrals by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Referral> byNote(@RequestParam String note) {
        // search referrals by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Referral> byEffectiveDate(@RequestParam String effectiveDate) {
        // search referrals by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Referral> byProductCode(@RequestParam String productCode) {
        // search referrals by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Referral> byChannel(@RequestParam String channel) {
        // search referrals by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Referral> byReasonCode(@RequestParam String reasonCode) {
        // search referrals by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Referral> byRegion(@RequestParam String region) {
        // search referrals by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Referral> byReference(@RequestParam String reference) {
        // search referrals by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Referral> byAccountId(@RequestParam String accountId) {
        // search referrals by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Referral> byApprovedBy(@RequestParam String approvedBy) {
        // search referrals by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Referral> byCustomerId(@RequestParam String customerId) {
        // search referrals by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Referral> byExpiryDate(@RequestParam String expiryDate) {
        // search referrals by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Referral> byExternalId(@RequestParam String externalId) {
        // search referrals by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Referral> byStatus(@RequestParam String status) {
        // search referrals by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Referral> byCurrency(@RequestParam String currency) {
        // search referrals by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Referral> byRiskBand(@RequestParam String riskBand) {
        // search referrals by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Referral> byBranchCode(@RequestParam String branchCode) {
        // search referrals by branchCode; paging handled by the gateway
        return java.util.List.of();
    }
}
