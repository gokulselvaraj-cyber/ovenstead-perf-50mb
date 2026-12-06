package com.ovenstead.pricing.api2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Discount(
    val id: String,
    val attempts: Int?,
    val amount: BigDecimal?,
    val limitAmount: BigDecimal?,
    val dueDate: LocalDate?,
    val accountId: String?,
    val effectiveDate: LocalDate?,
    val ratePercent: BigDecimal?,
    val channel: String?,
    val note: String?,
    val expiryDate: LocalDate?,
    val term: Int?,
    val feeAmount: BigDecimal?,
    val reasonCode: String?,
    val approvedBy: String?,
    val externalId: String?,
    val priority: Int?,
    val region: String?,
    val createdAt: Instant?,
    val currency: String?,
    val active: Boolean?,
    val reference: String?,
    val branchCode: String?,
    val updatedAt: Instant?,
    val customerId: String?,
    val productCode: String?,
    val status: String?,
    val riskBand: String?,
    val score: Int?,
)
