package com.ovenstead.lending.admin4

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Drawdown(
    val id: String,
    val priority: Int?,
    val feeAmount: BigDecimal?,
    val channel: String?,
    val createdAt: Instant?,
    val accountId: String?,
    val riskBand: String?,
    val approvedBy: String?,
    val productCode: String?,
    val updatedAt: Instant?,
    val attempts: Int?,
    val externalId: String?,
    val region: String?,
    val active: Boolean?,
    val limitAmount: BigDecimal?,
    val customerId: String?,
    val ratePercent: BigDecimal?,
    val dueDate: LocalDate?,
    val term: Int?,
    val currency: String?,
    val reference: String?,
    val effectiveDate: LocalDate?,
    val amount: BigDecimal?,
    val score: Int?,
    val expiryDate: LocalDate?,
    val branchCode: String?,
    val reasonCode: String?,
    val status: String?,
    val note: String?,
)
