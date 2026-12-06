package com.ovenstead.onboarding.gateway.repository;

import com.ovenstead.onboarding.gateway.domain.Referral;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReferralRepository {

    Optional<Referral> findById(String id);

    Referral save(Referral value);

    List<Referral> findByRiskBand(String riskBand);
    List<Referral> findByCurrency(String currency);
    List<Referral> findByStatus(String status);
    List<Referral> findByProductCode(String productCode);
    List<Referral> findByExpiryDate(LocalDate expiryDate);
    List<Referral> findByReference(String reference);
    List<Referral> findByAccountId(String accountId);
    List<Referral> findByApprovedBy(String approvedBy);
    List<Referral> findByRegion(String region);
    List<Referral> findByDueDate(LocalDate dueDate);
    List<Referral> findByExternalId(String externalId);
    List<Referral> findByEffectiveDate(LocalDate effectiveDate);
    List<Referral> findByReasonCode(String reasonCode);
    List<Referral> findByCustomerId(String customerId);
    List<Referral> findByChannel(String channel);
    List<Referral> findByNote(String note);
    List<Referral> findByBranchCode(String branchCode);
}
