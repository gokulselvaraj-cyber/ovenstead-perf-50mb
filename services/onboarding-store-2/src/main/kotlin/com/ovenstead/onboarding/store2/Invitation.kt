package com.ovenstead.onboarding.store2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Invitation(
    val id: String,
    val status: String?,
    val note: String?,
    val ratePercent: BigDecimal?,
    val currency: String?,
    val amount: BigDecimal?,
    val effectiveDate: LocalDate?,
    val feeAmount: BigDecimal?,
    val accountId: String?,
    val region: String?,
    val reasonCode: String?,
    val updatedAt: Instant?,
    val score: Int?,
    val channel: String?,
    val riskBand: String?,
    val dueDate: LocalDate?,
    val customerId: String?,
    val active: Boolean?,
    val priority: Int?,
    val reference: String?,
    val branchCode: String?,
    val expiryDate: LocalDate?,
    val productCode: String?,
    val limitAmount: BigDecimal?,
    val attempts: Int?,
    val externalId: String?,
    val term: Int?,
    val createdAt: Instant?,
    val approvedBy: String?,
)
