package com.ovenstead.lending.events3

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Drawdown(
    val id: String,
    val term: Int?,
    val riskBand: String?,
    val expiryDate: LocalDate?,
    val region: String?,
    val limitAmount: BigDecimal?,
    val effectiveDate: LocalDate?,
    val feeAmount: BigDecimal?,
    val approvedBy: String?,
    val dueDate: LocalDate?,
    val updatedAt: Instant?,
    val currency: String?,
    val status: String?,
    val reasonCode: String?,
    val amount: BigDecimal?,
    val channel: String?,
    val priority: Int?,
    val customerId: String?,
    val score: Int?,
    val reference: String?,
    val accountId: String?,
    val createdAt: Instant?,
    val ratePercent: BigDecimal?,
    val branchCode: String?,
    val productCode: String?,
    val attempts: Int?,
    val externalId: String?,
    val active: Boolean?,
    val note: String?,
)
