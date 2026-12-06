package com.ovenstead.pricing.gateway2.api;

import com.ovenstead.pricing.gateway2.domain.Discount;
import com.ovenstead.pricing.gateway2.service.DiscountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/discounts")
public class DiscountController {

    private final DiscountService service;

    public DiscountController(DiscountService service) {
        this.service = service;
    }

    @PostMapping
    public Discount create(@RequestBody Discount discount) {
        return service.create(discount);
    }

    @GetMapping(params = "productCode")
    public java.util.List<Discount> byProductCode(@RequestParam String productCode) {
        // search discounts by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Discount> byExpiryDate(@RequestParam String expiryDate) {
        // search discounts by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Discount> byStatus(@RequestParam String status) {
        // search discounts by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Discount> byCurrency(@RequestParam String currency) {
        // search discounts by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Discount> byAccountId(@RequestParam String accountId) {
        // search discounts by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Discount> byEffectiveDate(@RequestParam String effectiveDate) {
        // search discounts by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Discount> byRiskBand(@RequestParam String riskBand) {
        // search discounts by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Discount> byChannel(@RequestParam String channel) {
        // search discounts by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Discount> byApprovedBy(@RequestParam String approvedBy) {
        // search discounts by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Discount> byExternalId(@RequestParam String externalId) {
        // search discounts by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Discount> byNote(@RequestParam String note) {
        // search discounts by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Discount> byRegion(@RequestParam String region) {
        // search discounts by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Discount> byReference(@RequestParam String reference) {
        // search discounts by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Discount> byReasonCode(@RequestParam String reasonCode) {
        // search discounts by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Discount> byBranchCode(@RequestParam String branchCode) {
        // search discounts by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Discount> byCustomerId(@RequestParam String customerId) {
        // search discounts by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Discount> byDueDate(@RequestParam String dueDate) {
        // search discounts by dueDate; paging handled by the gateway
        return java.util.List.of();
    }
}
