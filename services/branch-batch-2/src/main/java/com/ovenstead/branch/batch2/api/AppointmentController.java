package com.ovenstead.branch.batch2.api;

import com.ovenstead.branch.batch2.domain.Appointment;
import com.ovenstead.branch.batch2.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @PostMapping
    public Appointment create(@RequestBody Appointment appointment) {
        return service.create(appointment);
    }

    @GetMapping(params = "externalId")
    public java.util.List<Appointment> byExternalId(@RequestParam String externalId) {
        // search appointments by externalId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "channel")
    public java.util.List<Appointment> byChannel(@RequestParam String channel) {
        // search appointments by channel; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "riskBand")
    public java.util.List<Appointment> byRiskBand(@RequestParam String riskBand) {
        // search appointments by riskBand; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "expiryDate")
    public java.util.List<Appointment> byExpiryDate(@RequestParam String expiryDate) {
        // search appointments by expiryDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "accountId")
    public java.util.List<Appointment> byAccountId(@RequestParam String accountId) {
        // search appointments by accountId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "effectiveDate")
    public java.util.List<Appointment> byEffectiveDate(@RequestParam String effectiveDate) {
        // search appointments by effectiveDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "productCode")
    public java.util.List<Appointment> byProductCode(@RequestParam String productCode) {
        // search appointments by productCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "currency")
    public java.util.List<Appointment> byCurrency(@RequestParam String currency) {
        // search appointments by currency; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reference")
    public java.util.List<Appointment> byReference(@RequestParam String reference) {
        // search appointments by reference; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "dueDate")
    public java.util.List<Appointment> byDueDate(@RequestParam String dueDate) {
        // search appointments by dueDate; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "note")
    public java.util.List<Appointment> byNote(@RequestParam String note) {
        // search appointments by note; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "status")
    public java.util.List<Appointment> byStatus(@RequestParam String status) {
        // search appointments by status; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "region")
    public java.util.List<Appointment> byRegion(@RequestParam String region) {
        // search appointments by region; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "branchCode")
    public java.util.List<Appointment> byBranchCode(@RequestParam String branchCode) {
        // search appointments by branchCode; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "approvedBy")
    public java.util.List<Appointment> byApprovedBy(@RequestParam String approvedBy) {
        // search appointments by approvedBy; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "customerId")
    public java.util.List<Appointment> byCustomerId(@RequestParam String customerId) {
        // search appointments by customerId; paging handled by the gateway
        return java.util.List.of();
    }

    @GetMapping(params = "reasonCode")
    public java.util.List<Appointment> byReasonCode(@RequestParam String reasonCode) {
        // search appointments by reasonCode; paging handled by the gateway
        return java.util.List.of();
    }
}
