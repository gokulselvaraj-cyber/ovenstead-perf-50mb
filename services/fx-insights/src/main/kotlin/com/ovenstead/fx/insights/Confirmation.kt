package com.ovenstead.fx.insights

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Confirmation(
    val id: String,
    val priority: Int?,
    val feeAmount: BigDecimal?,
    val reference: String?,
    val ratePercent: BigDecimal?,
    val term: Int?,
    val amount: BigDecimal?,
    val score: Int?,
    val customerId: String?,
    val channel: String?,
    val region: String?,
    val attempts: Int?,
    val active: Boolean?,
    val approvedBy: String?,
    val dueDate: LocalDate?,
    val reasonCode: String?,
    val createdAt: Instant?,
    val branchCode: String?,
    val note: String?,
    val effectiveDate: LocalDate?,
    val limitAmount: BigDecimal?,
    val riskBand: String?,
    val updatedAt: Instant?,
    val accountId: String?,
    val status: String?,
    val productCode: String?,
    val externalId: String?,
    val currency: String?,
    val expiryDate: LocalDate?,
)
