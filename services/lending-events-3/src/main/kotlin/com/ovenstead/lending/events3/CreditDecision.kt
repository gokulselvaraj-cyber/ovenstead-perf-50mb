package com.ovenstead.lending.events3

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class CreditDecision(
    val id: String,
    val externalId: String?,
    val active: Boolean?,
    val reference: String?,
    val feeAmount: BigDecimal?,
    val note: String?,
    val customerId: String?,
    val expiryDate: LocalDate?,
    val attempts: Int?,
    val ratePercent: BigDecimal?,
    val limitAmount: BigDecimal?,
    val reasonCode: String?,
    val amount: BigDecimal?,
    val riskBand: String?,
    val region: String?,
    val effectiveDate: LocalDate?,
    val status: String?,
    val createdAt: Instant?,
    val channel: String?,
    val currency: String?,
    val term: Int?,
    val approvedBy: String?,
    val productCode: String?,
    val updatedAt: Instant?,
    val accountId: String?,
    val dueDate: LocalDate?,
    val priority: Int?,
    val branchCode: String?,
    val score: Int?,
)
