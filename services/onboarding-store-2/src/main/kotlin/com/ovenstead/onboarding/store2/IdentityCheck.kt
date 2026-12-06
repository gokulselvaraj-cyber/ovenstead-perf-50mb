package com.ovenstead.onboarding.store2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class IdentityCheck(
    val id: String,
    val customerId: String?,
    val riskBand: String?,
    val accountId: String?,
    val branchCode: String?,
    val externalId: String?,
    val updatedAt: Instant?,
    val channel: String?,
    val feeAmount: BigDecimal?,
    val approvedBy: String?,
    val createdAt: Instant?,
    val region: String?,
    val limitAmount: BigDecimal?,
    val reference: String?,
    val note: String?,
    val attempts: Int?,
    val priority: Int?,
    val currency: String?,
    val term: Int?,
    val expiryDate: LocalDate?,
    val ratePercent: BigDecimal?,
    val active: Boolean?,
    val status: String?,
    val reasonCode: String?,
    val effectiveDate: LocalDate?,
    val amount: BigDecimal?,
    val dueDate: LocalDate?,
    val productCode: String?,
    val score: Int?,
)
