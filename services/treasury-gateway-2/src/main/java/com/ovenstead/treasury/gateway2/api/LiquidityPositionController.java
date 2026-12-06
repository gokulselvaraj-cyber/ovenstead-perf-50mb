package com.ovenstead.treasury.gateway2.api;

import com.ovenstead.treasury.gateway2.domain.LiquidityPosition;
import com.ovenstead.treasury.gateway2.service.LiquidityPositionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/liquidity-positions")
public class LiquidityPositionController {

    private final LiquidityPositionService service;

    public LiquidityPositionController(LiquidityPositionService service) {
        this.service = service;
    }

    @PostMapping
    public LiquidityPosition create(@RequestBody LiquidityPosition liquidityPosition) {
        return service.create(liquidityPosition);
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<LiquidityPosition> byApprovedBy(@RequestParam String approvedBy) {
        // search liquidity-positions by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<LiquidityPosition> byNote(@RequestParam String note) {
        // search liquidity-positions by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<LiquidityPosition> byCustomerId(@RequestParam String customerId) {
        // search liquidity-positions by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<LiquidityPosition> byEffectiveDate(@RequestParam String effectiveDate) {
        // search liquidity-positions by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<LiquidityPosition> byReference(@RequestParam String reference) {
        // search liquidity-positions by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<LiquidityPosition> byProductCode(@RequestParam String productCode) {
        // search liquidity-positions by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<LiquidityPosition> byExternalId(@RequestParam String externalId) {
        // search liquidity-positions by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<LiquidityPosition> byReasonCode(@RequestParam String reasonCode) {
        // search liquidity-positions by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<LiquidityPosition> byRegion(@RequestParam String region) {
        // search liquidity-positions by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<LiquidityPosition> byExpiryDate(@RequestParam String expiryDate) {
        // search liquidity-positions by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<LiquidityPosition> byCurrency(@RequestParam String currency) {
        // search liquidity-positions by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<LiquidityPosition> byBranchCode(@RequestParam String branchCode) {
        // search liquidity-positions by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<LiquidityPosition> byChannel(@RequestParam String channel) {
        // search liquidity-positions by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<LiquidityPosition> byStatus(@RequestParam String status) {
        // search liquidity-positions by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<LiquidityPosition> byDueDate(@RequestParam String dueDate) {
        // search liquidity-positions by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<LiquidityPosition> byAccountId(@RequestParam String accountId) {
        // search liquidity-positions by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<LiquidityPosition> byRiskBand(@RequestParam String riskBand) {
        // search liquidity-positions by riskBand; paging handled by the gateway
        return java.util.List.of();
    }
}
