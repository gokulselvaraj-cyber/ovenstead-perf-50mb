package com.ovenstead.pricing.api

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class PriceBook(
    val id: String,
    val region: String?,
    val riskBand: String?,
    val note: String?,
    val currency: String?,
    val externalId: String?,
    val reference: String?,
    val priority: Int?,
    val approvedBy: String?,
    val active: Boolean?,
    val amount: BigDecimal?,
    val term: Int?,
    val status: String?,
    val feeAmount: BigDecimal?,
    val customerId: String?,
    val attempts: Int?,
    val productCode: String?,
    val score: Int?,
    val reasonCode: String?,
    val accountId: String?,
    val channel: String?,
    val effectiveDate: LocalDate?,
    val ratePercent: BigDecimal?,
    val dueDate: LocalDate?,
    val limitAmount: BigDecimal?,
    val branchCode: String?,
    val updatedAt: Instant?,
    val expiryDate: LocalDate?,
    val createdAt: Instant?,
)
