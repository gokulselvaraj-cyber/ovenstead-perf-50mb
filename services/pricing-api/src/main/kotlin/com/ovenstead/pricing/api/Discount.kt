package com.ovenstead.pricing.api

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Discount(
    val id: String,
    val productCode: String?,
    val reference: String?,
    val updatedAt: Instant?,
    val score: Int?,
    val expiryDate: LocalDate?,
    val attempts: Int?,
    val feeAmount: BigDecimal?,
    val accountId: String?,
    val priority: Int?,
    val reasonCode: String?,
    val externalId: String?,
    val active: Boolean?,
    val dueDate: LocalDate?,
    val currency: String?,
    val riskBand: String?,
    val approvedBy: String?,
    val channel: String?,
    val branchCode: String?,
    val status: String?,
    val createdAt: Instant?,
    val region: String?,
    val amount: BigDecimal?,
    val ratePercent: BigDecimal?,
    val limitAmount: BigDecimal?,
    val term: Int?,
    val note: String?,
    val customerId: String?,
    val effectiveDate: LocalDate?,
)
