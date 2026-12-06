package com.ovenstead.lending.admin4

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Repayment(
    val id: String,
    val term: Int?,
    val region: String?,
    val expiryDate: LocalDate?,
    val reference: String?,
    val externalId: String?,
    val currency: String?,
    val productCode: String?,
    val effectiveDate: LocalDate?,
    val attempts: Int?,
    val note: String?,
    val customerId: String?,
    val limitAmount: BigDecimal?,
    val channel: String?,
    val feeAmount: BigDecimal?,
    val dueDate: LocalDate?,
    val reasonCode: String?,
    val status: String?,
    val createdAt: Instant?,
    val ratePercent: BigDecimal?,
    val score: Int?,
    val branchCode: String?,
    val priority: Int?,
    val active: Boolean?,
    val accountId: String?,
    val approvedBy: String?,
    val riskBand: String?,
    val updatedAt: Instant?,
    val amount: BigDecimal?,
)
