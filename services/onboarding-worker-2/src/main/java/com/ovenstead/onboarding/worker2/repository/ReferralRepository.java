package com.ovenstead.onboarding.worker2.repository;

import com.ovenstead.onboarding.worker2.domain.Referral;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReferralRepository {

    Optional<Referral> findById(String id);

    Referral save(Referral value);

    List<Referral> findByDueDate(LocalDate dueDate);
    List<Referral> findByNote(String note);
    List<Referral> findByEffectiveDate(LocalDate effectiveDate);
    List<Referral> findByProductCode(String productCode);
    List<Referral> findByChannel(String channel);
    List<Referral> findByReasonCode(String reasonCode);
    List<Referral> findByRegion(String region);
    List<Referral> findByReference(String reference);
    List<Referral> findByAccountId(String accountId);
    List<Referral> findByApprovedBy(String approvedBy);
    List<Referral> findByCustomerId(String customerId);
    List<Referral> findByExpiryDate(LocalDate expiryDate);
    List<Referral> findByExternalId(String externalId);
    List<Referral> findByStatus(String status);
    List<Referral> findByCurrency(String currency);
    List<Referral> findByRiskBand(String riskBand);
    List<Referral> findByBranchCode(String branchCode);
}
