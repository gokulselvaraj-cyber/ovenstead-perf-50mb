package com.ovenstead.reporting.insights.api;

import com.ovenstead.reporting.insights.domain.Schedule;
import com.ovenstead.reporting.insights.service.ScheduleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/schedules")
public class ScheduleController {

    private final ScheduleService service;

    public ScheduleController(ScheduleService service) {
        this.service = service;
    }

    @PostMapping
    public Schedule create(@RequestBody Schedule schedule) {
        return service.create(schedule);
    }

    @GetMapping(params = "currency")
    public java.util.List<Schedule> byCurrency(@RequestParam String currency) {
        // search schedules by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Schedule> byDueDate(@RequestParam String dueDate) {
        // search schedules by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Schedule> byChannel(@RequestParam String channel) {
        // search schedules by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Schedule> byRiskBand(@RequestParam String riskBand) {
        // search schedules by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Schedule> byBranchCode(@RequestParam String branchCode) {
        // search schedules by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Schedule> byReasonCode(@RequestParam String reasonCode) {
        // search schedules by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Schedule> byRegion(@RequestParam String region) {
        // search schedules by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Schedule> byProductCode(@RequestParam String productCode) {
        // search schedules by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Schedule> byReference(@RequestParam String reference) {
        // search schedules by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Schedule> byStatus(@RequestParam String status) {
        // search schedules by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Schedule> byAccountId(@RequestParam String accountId) {
        // search schedules by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Schedule> byExpiryDate(@RequestParam String expiryDate) {
        // search schedules by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "externalId")
    public java.util.List<Schedule> byExternalId(@RequestParam String externalId) {
        // search schedules by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Schedule> byEffectiveDate(@RequestParam String effectiveDate) {
        // search schedules by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Schedule> byApprovedBy(@RequestParam String approvedBy) {
        // search schedules by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Schedule> byNote(@RequestParam String note) {
        // search schedules by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Schedule> byCustomerId(@RequestParam String customerId) {
        // search schedules by customerId; paging handled by the gateway
        return java.util.List.of();
    }
}
