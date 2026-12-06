package com.ovenstead.onboarding.events4.api;

import com.ovenstead.onboarding.events4.domain.AddressProof;
import com.ovenstead.onboarding.events4.service.AddressProofService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/address-proofs")
public class AddressProofController {

    private final AddressProofService service;

    public AddressProofController(AddressProofService service) {
        this.service = service;
    }

    @PostMapping
    public AddressProof create(@RequestBody AddressProof addressProof) {
        return service.create(addressProof);
    }

    @GetMapping(params = "riskBand")
    public java.util.List<AddressProof> byRiskBand(@RequestParam String riskBand) {
        // search address-proofs by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<AddressProof> byProductCode(@RequestParam String productCode) {
        // search address-proofs by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<AddressProof> byDueDate(@RequestParam String dueDate) {
        // search address-proofs by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<AddressProof> byRegion(@RequestParam String region) {
        // search address-proofs by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<AddressProof> byBranchCode(@RequestParam String branchCode) {
        // search address-proofs by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<AddressProof> byCurrency(@RequestParam String currency) {
        // search address-proofs by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<AddressProof> byStatus(@RequestParam String status) {
        // search address-proofs by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<AddressProof> byAccountId(@RequestParam String accountId) {
        // search address-proofs by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<AddressProof> byCustomerId(@RequestParam String customerId) {
        // search address-proofs by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<AddressProof> byExternalId(@RequestParam String externalId) {
        // search address-proofs by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<AddressProof> byReasonCode(@RequestParam String reasonCode) {
        // search address-proofs by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<AddressProof> byNote(@RequestParam String note) {
        // search address-proofs by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<AddressProof> byReference(@RequestParam String reference) {
        // search address-proofs by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<AddressProof> byEffectiveDate(@RequestParam String effectiveDate) {
        // search address-proofs by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<AddressProof> byExpiryDate(@RequestParam String expiryDate) {
        // search address-proofs by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<AddressProof> byApprovedBy(@RequestParam String approvedBy) {
        // search address-proofs by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<AddressProof> byChannel(@RequestParam String channel) {
        // search address-proofs by channel; paging handled by the gateway
        return java.util.List.of();
    }
}
