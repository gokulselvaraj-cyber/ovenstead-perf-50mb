package com.ovenstead.lending.events3

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class LoanApplication(
    val id: String,
    val ratePercent: BigDecimal?,
    val expiryDate: LocalDate?,
    val reasonCode: String?,
    val active: Boolean?,
    val branchCode: String?,
    val updatedAt: Instant?,
    val approvedBy: String?,
    val score: Int?,
    val reference: String?,
    val limitAmount: BigDecimal?,
    val term: Int?,
    val channel: String?,
    val region: String?,
    val accountId: String?,
    val effectiveDate: LocalDate?,
    val customerId: String?,
    val status: String?,
    val note: String?,
    val riskBand: String?,
    val priority: Int?,
    val externalId: String?,
    val productCode: String?,
    val currency: String?,
    val feeAmount: BigDecimal?,
    val attempts: Int?,
    val createdAt: Instant?,
    val dueDate: LocalDate?,
    val amount: BigDecimal?,
)
