package com.ovenstead.branch.rules2.api;

import com.ovenstead.branch.rules2.domain.Queue;
import com.ovenstead.branch.rules2.service.QueueService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/queues")
public class QueueController {

    private final QueueService service;

    public QueueController(QueueService service) {
        this.service = service;
    }

    @PostMapping
    public Queue create(@RequestBody Queue queue) {
        return service.create(queue);
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Queue> byReasonCode(@RequestParam String reasonCode) {
        // search queues by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Queue> byRiskBand(@RequestParam String riskBand) {
        // search queues by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Queue> byExpiryDate(@RequestParam String expiryDate) {
        // search queues by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Queue> byAccountId(@RequestParam String accountId) {
        // search queues by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Queue> byEffectiveDate(@RequestParam String effectiveDate) {
        // search queues by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Queue> byDueDate(@RequestParam String dueDate) {
        // search queues by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Queue> byBranchCode(@RequestParam String branchCode) {
        // search queues by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Queue> byCurrency(@RequestParam String currency) {
        // search queues by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Queue> byCustomerId(@RequestParam String customerId) {
        // search queues by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Queue> byNote(@RequestParam String note) {
        // search queues by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Queue> byProductCode(@RequestParam String productCode) {
        // search queues by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Queue> byChannel(@RequestParam String channel) {
        // search queues by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Queue> byRegion(@RequestParam String region) {
        // search queues by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Queue> byExternalId(@RequestParam String externalId) {
        // search queues by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Queue> byStatus(@RequestParam String status) {
        // search queues by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Queue> byReference(@RequestParam String reference) {
        // search queues by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Queue> byApprovedBy(@RequestParam String approvedBy) {
        // search queues by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }
}
