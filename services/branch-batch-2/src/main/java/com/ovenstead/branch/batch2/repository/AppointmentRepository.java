package com.ovenstead.branch.batch2.repository;

import com.ovenstead.branch.batch2.domain.Appointment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {

    Optional<Appointment> findById(String id);

    Appointment save(Appointment value);

    List<Appointment> findByExternalId(String externalId);
    List<Appointment> findByChannel(String channel);
    List<Appointment> findByRiskBand(String riskBand);
    List<Appointment> findByExpiryDate(LocalDate expiryDate);
    List<Appointment> findByAccountId(String accountId);
    List<Appointment> findByEffectiveDate(LocalDate effectiveDate);
    List<Appointment> findByProductCode(String productCode);
    List<Appointment> findByCurrency(String currency);
    List<Appointment> findByReference(String reference);
    List<Appointment> findByDueDate(LocalDate dueDate);
    List<Appointment> findByNote(String note);
    List<Appointment> findByStatus(String status);
    List<Appointment> findByRegion(String region);
    List<Appointment> findByBranchCode(String branchCode);
    List<Appointment> findByApprovedBy(String approvedBy);
    List<Appointment> findByCustomerId(String customerId);
    List<Appointment> findByReasonCode(String reasonCode);
}
