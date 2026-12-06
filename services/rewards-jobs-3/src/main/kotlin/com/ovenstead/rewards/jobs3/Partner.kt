package com.ovenstead.rewards.jobs3

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Partner(
    val id: String,
    val channel: String?,
    val createdAt: Instant?,
    val reasonCode: String?,
    val branchCode: String?,
    val score: Int?,
    val priority: Int?,
    val effectiveDate: LocalDate?,
    val accountId: String?,
    val currency: String?,
    val approvedBy: String?,
    val productCode: String?,
    val customerId: String?,
    val expiryDate: LocalDate?,
    val dueDate: LocalDate?,
    val ratePercent: BigDecimal?,
    val riskBand: String?,
    val region: String?,
    val status: String?,
    val term: Int?,
    val amount: BigDecimal?,
    val attempts: Int?,
    val feeAmount: BigDecimal?,
    val reference: String?,
    val limitAmount: BigDecimal?,
    val active: Boolean?,
    val note: String?,
    val externalId: String?,
    val updatedAt: Instant?,
)
