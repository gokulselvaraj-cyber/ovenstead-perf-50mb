package com.ovenstead.rewards.jobs3

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class RewardAccount(
    val id: String,
    val riskBand: String?,
    val score: Int?,
    val amount: BigDecimal?,
    val active: Boolean?,
    val reasonCode: String?,
    val currency: String?,
    val effectiveDate: LocalDate?,
    val expiryDate: LocalDate?,
    val priority: Int?,
    val customerId: String?,
    val productCode: String?,
    val feeAmount: BigDecimal?,
    val accountId: String?,
    val createdAt: Instant?,
    val limitAmount: BigDecimal?,
    val externalId: String?,
    val channel: String?,
    val dueDate: LocalDate?,
    val note: String?,
    val region: String?,
    val approvedBy: String?,
    val ratePercent: BigDecimal?,
    val attempts: Int?,
    val status: String?,
    val term: Int?,
    val branchCode: String?,
    val updatedAt: Instant?,
    val reference: String?,
)
