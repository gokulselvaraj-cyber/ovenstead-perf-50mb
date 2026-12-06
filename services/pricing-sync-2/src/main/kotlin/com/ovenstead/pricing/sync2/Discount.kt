package com.ovenstead.pricing.sync2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Discount(
    val id: String,
    val score: Int?,
    val feeAmount: BigDecimal?,
    val currency: String?,
    val externalId: String?,
    val term: Int?,
    val createdAt: Instant?,
    val attempts: Int?,
    val accountId: String?,
    val reasonCode: String?,
    val expiryDate: LocalDate?,
    val status: String?,
    val region: String?,
    val riskBand: String?,
    val branchCode: String?,
    val limitAmount: BigDecimal?,
    val customerId: String?,
    val effectiveDate: LocalDate?,
    val ratePercent: BigDecimal?,
    val updatedAt: Instant?,
    val dueDate: LocalDate?,
    val priority: Int?,
    val active: Boolean?,
    val amount: BigDecimal?,
    val approvedBy: String?,
    val channel: String?,
    val productCode: String?,
    val note: String?,
    val reference: String?,
)
