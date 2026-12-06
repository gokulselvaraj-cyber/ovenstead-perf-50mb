package com.ovenstead.lending.events3

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Repayment(
    val id: String,
    val score: Int?,
    val priority: Int?,
    val region: String?,
    val status: String?,
    val note: String?,
    val reasonCode: String?,
    val createdAt: Instant?,
    val branchCode: String?,
    val approvedBy: String?,
    val updatedAt: Instant?,
    val accountId: String?,
    val riskBand: String?,
    val active: Boolean?,
    val term: Int?,
    val currency: String?,
    val dueDate: LocalDate?,
    val limitAmount: BigDecimal?,
    val externalId: String?,
    val attempts: Int?,
    val effectiveDate: LocalDate?,
    val feeAmount: BigDecimal?,
    val expiryDate: LocalDate?,
    val productCode: String?,
    val customerId: String?,
    val ratePercent: BigDecimal?,
    val reference: String?,
    val channel: String?,
    val amount: BigDecimal?,
)
