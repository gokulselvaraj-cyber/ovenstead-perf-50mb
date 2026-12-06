package com.ovenstead.lending.admin4

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class LoanApplication(
    val id: String,
    val ratePercent: BigDecimal?,
    val customerId: String?,
    val region: String?,
    val effectiveDate: LocalDate?,
    val score: Int?,
    val dueDate: LocalDate?,
    val note: String?,
    val attempts: Int?,
    val currency: String?,
    val term: Int?,
    val channel: String?,
    val branchCode: String?,
    val active: Boolean?,
    val createdAt: Instant?,
    val productCode: String?,
    val priority: Int?,
    val reasonCode: String?,
    val reference: String?,
    val accountId: String?,
    val feeAmount: BigDecimal?,
    val limitAmount: BigDecimal?,
    val amount: BigDecimal?,
    val status: String?,
    val expiryDate: LocalDate?,
    val approvedBy: String?,
    val externalId: String?,
    val updatedAt: Instant?,
    val riskBand: String?,
)
