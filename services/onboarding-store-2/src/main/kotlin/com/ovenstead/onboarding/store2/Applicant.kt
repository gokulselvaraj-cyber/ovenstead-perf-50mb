package com.ovenstead.onboarding.store2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Applicant(
    val id: String,
    val branchCode: String?,
    val amount: BigDecimal?,
    val feeAmount: BigDecimal?,
    val status: String?,
    val ratePercent: BigDecimal?,
    val score: Int?,
    val externalId: String?,
    val limitAmount: BigDecimal?,
    val active: Boolean?,
    val createdAt: Instant?,
    val expiryDate: LocalDate?,
    val attempts: Int?,
    val currency: String?,
    val region: String?,
    val accountId: String?,
    val dueDate: LocalDate?,
    val riskBand: String?,
    val productCode: String?,
    val reference: String?,
    val priority: Int?,
    val term: Int?,
    val note: String?,
    val channel: String?,
    val approvedBy: String?,
    val customerId: String?,
    val reasonCode: String?,
    val effectiveDate: LocalDate?,
    val updatedAt: Instant?,
)
