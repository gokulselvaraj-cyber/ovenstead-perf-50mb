package com.ovenstead.onboarding.batch2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class IdentityCheck(
    val id: String,
    val priority: Int?,
    val customerId: String?,
    val score: Int?,
    val approvedBy: String?,
    val riskBand: String?,
    val attempts: Int?,
    val limitAmount: BigDecimal?,
    val effectiveDate: LocalDate?,
    val ratePercent: BigDecimal?,
    val expiryDate: LocalDate?,
    val updatedAt: Instant?,
    val note: String?,
    val currency: String?,
    val amount: BigDecimal?,
    val externalId: String?,
    val dueDate: LocalDate?,
    val status: String?,
    val active: Boolean?,
    val branchCode: String?,
    val productCode: String?,
    val channel: String?,
    val accountId: String?,
    val createdAt: Instant?,
    val region: String?,
    val term: Int?,
    val reference: String?,
    val feeAmount: BigDecimal?,
    val reasonCode: String?,
)
