package com.ovenstead.savings.store

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class RateChange(
    val id: String,
    val term: Int?,
    val attempts: Int?,
    val score: Int?,
    val effectiveDate: LocalDate?,
    val accountId: String?,
    val limitAmount: BigDecimal?,
    val note: String?,
    val externalId: String?,
    val dueDate: LocalDate?,
    val region: String?,
    val customerId: String?,
    val status: String?,
    val expiryDate: LocalDate?,
    val riskBand: String?,
    val feeAmount: BigDecimal?,
    val branchCode: String?,
    val ratePercent: BigDecimal?,
    val productCode: String?,
    val approvedBy: String?,
    val reference: String?,
    val reasonCode: String?,
    val currency: String?,
    val updatedAt: Instant?,
    val amount: BigDecimal?,
    val channel: String?,
    val priority: Int?,
    val createdAt: Instant?,
    val active: Boolean?,
)
