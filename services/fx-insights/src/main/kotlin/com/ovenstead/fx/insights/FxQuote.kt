package com.ovenstead.fx.insights

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class FxQuote(
    val id: String,
    val region: String?,
    val productCode: String?,
    val expiryDate: LocalDate?,
    val attempts: Int?,
    val channel: String?,
    val accountId: String?,
    val customerId: String?,
    val amount: BigDecimal?,
    val note: String?,
    val reasonCode: String?,
    val feeAmount: BigDecimal?,
    val branchCode: String?,
    val priority: Int?,
    val riskBand: String?,
    val updatedAt: Instant?,
    val reference: String?,
    val createdAt: Instant?,
    val limitAmount: BigDecimal?,
    val term: Int?,
    val dueDate: LocalDate?,
    val approvedBy: String?,
    val currency: String?,
    val score: Int?,
    val effectiveDate: LocalDate?,
    val status: String?,
    val externalId: String?,
    val active: Boolean?,
    val ratePercent: BigDecimal?,
)
