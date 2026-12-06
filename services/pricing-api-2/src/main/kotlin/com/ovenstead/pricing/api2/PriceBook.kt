package com.ovenstead.pricing.api2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class PriceBook(
    val id: String,
    val branchCode: String?,
    val riskBand: String?,
    val approvedBy: String?,
    val reference: String?,
    val effectiveDate: LocalDate?,
    val attempts: Int?,
    val updatedAt: Instant?,
    val status: String?,
    val currency: String?,
    val customerId: String?,
    val region: String?,
    val active: Boolean?,
    val expiryDate: LocalDate?,
    val productCode: String?,
    val feeAmount: BigDecimal?,
    val note: String?,
    val externalId: String?,
    val score: Int?,
    val amount: BigDecimal?,
    val reasonCode: String?,
    val dueDate: LocalDate?,
    val channel: String?,
    val priority: Int?,
    val createdAt: Instant?,
    val ratePercent: BigDecimal?,
    val term: Int?,
    val limitAmount: BigDecimal?,
    val accountId: String?,
)
