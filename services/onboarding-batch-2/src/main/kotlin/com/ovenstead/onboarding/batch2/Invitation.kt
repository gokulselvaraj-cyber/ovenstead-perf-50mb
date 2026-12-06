package com.ovenstead.onboarding.batch2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Invitation(
    val id: String,
    val approvedBy: String?,
    val externalId: String?,
    val feeAmount: BigDecimal?,
    val currency: String?,
    val createdAt: Instant?,
    val ratePercent: BigDecimal?,
    val branchCode: String?,
    val region: String?,
    val effectiveDate: LocalDate?,
    val reference: String?,
    val updatedAt: Instant?,
    val note: String?,
    val reasonCode: String?,
    val customerId: String?,
    val expiryDate: LocalDate?,
    val dueDate: LocalDate?,
    val accountId: String?,
    val limitAmount: BigDecimal?,
    val productCode: String?,
    val term: Int?,
    val amount: BigDecimal?,
    val attempts: Int?,
    val active: Boolean?,
    val riskBand: String?,
    val channel: String?,
    val priority: Int?,
    val score: Int?,
    val status: String?,
)
