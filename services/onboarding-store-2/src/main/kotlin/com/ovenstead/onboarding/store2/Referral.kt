package com.ovenstead.onboarding.store2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Referral(
    val id: String,
    val productCode: String?,
    val reasonCode: String?,
    val branchCode: String?,
    val active: Boolean?,
    val currency: String?,
    val customerId: String?,
    val term: Int?,
    val feeAmount: BigDecimal?,
    val score: Int?,
    val channel: String?,
    val updatedAt: Instant?,
    val note: String?,
    val status: String?,
    val effectiveDate: LocalDate?,
    val dueDate: LocalDate?,
    val createdAt: Instant?,
    val priority: Int?,
    val region: String?,
    val amount: BigDecimal?,
    val ratePercent: BigDecimal?,
    val expiryDate: LocalDate?,
    val approvedBy: String?,
    val reference: String?,
    val riskBand: String?,
    val externalId: String?,
    val limitAmount: BigDecimal?,
    val accountId: String?,
    val attempts: Int?,
)
