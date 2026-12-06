package com.ovenstead.savings.store

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Withdrawal(
    val id: String,
    val effectiveDate: LocalDate?,
    val feeAmount: BigDecimal?,
    val region: String?,
    val attempts: Int?,
    val reference: String?,
    val customerId: String?,
    val approvedBy: String?,
    val term: Int?,
    val channel: String?,
    val note: String?,
    val riskBand: String?,
    val reasonCode: String?,
    val accountId: String?,
    val expiryDate: LocalDate?,
    val externalId: String?,
    val amount: BigDecimal?,
    val active: Boolean?,
    val dueDate: LocalDate?,
    val priority: Int?,
    val limitAmount: BigDecimal?,
    val branchCode: String?,
    val ratePercent: BigDecimal?,
    val score: Int?,
    val currency: String?,
    val updatedAt: Instant?,
    val productCode: String?,
    val createdAt: Instant?,
    val status: String?,
)
