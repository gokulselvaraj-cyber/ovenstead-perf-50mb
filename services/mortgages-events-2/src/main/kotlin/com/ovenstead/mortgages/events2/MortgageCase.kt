package com.ovenstead.mortgages.events2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class MortgageCase(
    val id: String,
    val createdAt: Instant?,
    val ratePercent: BigDecimal?,
    val dueDate: LocalDate?,
    val score: Int?,
    val status: String?,
    val approvedBy: String?,
    val note: String?,
    val externalId: String?,
    val active: Boolean?,
    val accountId: String?,
    val productCode: String?,
    val expiryDate: LocalDate?,
    val attempts: Int?,
    val feeAmount: BigDecimal?,
    val riskBand: String?,
    val term: Int?,
    val branchCode: String?,
    val region: String?,
    val limitAmount: BigDecimal?,
    val customerId: String?,
    val currency: String?,
    val effectiveDate: LocalDate?,
    val priority: Int?,
    val updatedAt: Instant?,
    val amount: BigDecimal?,
    val reference: String?,
    val channel: String?,
    val reasonCode: String?,
)
