package com.ovenstead.rewards.jobs3

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Offer(
    val id: String,
    val reference: String?,
    val ratePercent: BigDecimal?,
    val productCode: String?,
    val riskBand: String?,
    val note: String?,
    val currency: String?,
    val limitAmount: BigDecimal?,
    val channel: String?,
    val reasonCode: String?,
    val approvedBy: String?,
    val status: String?,
    val customerId: String?,
    val dueDate: LocalDate?,
    val expiryDate: LocalDate?,
    val effectiveDate: LocalDate?,
    val createdAt: Instant?,
    val branchCode: String?,
    val externalId: String?,
    val accountId: String?,
    val feeAmount: BigDecimal?,
    val attempts: Int?,
    val score: Int?,
    val active: Boolean?,
    val priority: Int?,
    val region: String?,
    val updatedAt: Instant?,
    val term: Int?,
    val amount: BigDecimal?,
)
