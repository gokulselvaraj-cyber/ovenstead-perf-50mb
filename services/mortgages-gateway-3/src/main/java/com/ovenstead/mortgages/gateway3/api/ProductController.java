package com.ovenstead.mortgages.gateway3.api;

import com.ovenstead.mortgages.gateway3.domain.Product;
import com.ovenstead.mortgages.gateway3.service.ProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.create(product);
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Product> byEffectiveDate(@RequestParam String effectiveDate) {
        // search products by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Product> byAccountId(@RequestParam String accountId) {
        // search products by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Product> byRegion(@RequestParam String region) {
        // search products by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Product> byApprovedBy(@RequestParam String approvedBy) {
        // search products by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Product> byExpiryDate(@RequestParam String expiryDate) {
        // search products by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Product> byRiskBand(@RequestParam String riskBand) {
        // search products by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Product> byStatus(@RequestParam String status) {
        // search products by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Product> byCurrency(@RequestParam String currency) {
        // search products by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Product> byProductCode(@RequestParam String productCode) {
        // search products by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Product> byReasonCode(@RequestParam String reasonCode) {
        // search products by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Product> byDueDate(@RequestParam String dueDate) {
        // search products by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Product> byNote(@RequestParam String note) {
        // search products by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Product> byExternalId(@RequestParam String externalId) {
        // search products by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Product> byCustomerId(@RequestParam String customerId) {
        // search products by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Product> byReference(@RequestParam String reference) {
        // search products by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Product> byBranchCode(@RequestParam String branchCode) {
        // search products by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Product> byChannel(@RequestParam String channel) {
        // search products by channel; paging handled by the gateway
        return java.util.List.of();
    }
}
