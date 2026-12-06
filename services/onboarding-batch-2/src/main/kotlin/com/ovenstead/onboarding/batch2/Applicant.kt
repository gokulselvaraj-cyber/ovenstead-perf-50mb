package com.ovenstead.onboarding.batch2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Applicant(
    val id: String,
    val expiryDate: LocalDate?,
    val status: String?,
    val externalId: String?,
    val reasonCode: String?,
    val riskBand: String?,
    val reference: String?,
    val approvedBy: String?,
    val channel: String?,
    val amount: BigDecimal?,
    val updatedAt: Instant?,
    val priority: Int?,
    val score: Int?,
    val accountId: String?,
    val createdAt: Instant?,
    val note: String?,
    val dueDate: LocalDate?,
    val term: Int?,
    val productCode: String?,
    val ratePercent: BigDecimal?,
    val effectiveDate: LocalDate?,
    val attempts: Int?,
    val feeAmount: BigDecimal?,
    val branchCode: String?,
    val customerId: String?,
    val limitAmount: BigDecimal?,
    val region: String?,
    val currency: String?,
    val active: Boolean?,
)
