package com.ovenstead.rewards.jobs3

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Redemption(
    val id: String,
    val region: String?,
    val productCode: String?,
    val score: Int?,
    val reference: String?,
    val status: String?,
    val createdAt: Instant?,
    val dueDate: LocalDate?,
    val amount: BigDecimal?,
    val updatedAt: Instant?,
    val customerId: String?,
    val ratePercent: BigDecimal?,
    val approvedBy: String?,
    val priority: Int?,
    val currency: String?,
    val feeAmount: BigDecimal?,
    val attempts: Int?,
    val branchCode: String?,
    val active: Boolean?,
    val riskBand: String?,
    val expiryDate: LocalDate?,
    val reasonCode: String?,
    val externalId: String?,
    val note: String?,
    val accountId: String?,
    val limitAmount: BigDecimal?,
    val channel: String?,
    val effectiveDate: LocalDate?,
    val term: Int?,
)
