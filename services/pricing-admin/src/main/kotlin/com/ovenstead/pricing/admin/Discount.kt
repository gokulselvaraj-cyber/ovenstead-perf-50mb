package com.ovenstead.pricing.admin

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Discount(
    val id: String,
    val feeAmount: BigDecimal?,
    val accountId: String?,
    val amount: BigDecimal?,
    val branchCode: String?,
    val updatedAt: Instant?,
    val currency: String?,
    val attempts: Int?,
    val externalId: String?,
    val ratePercent: BigDecimal?,
    val term: Int?,
    val dueDate: LocalDate?,
    val active: Boolean?,
    val approvedBy: String?,
    val channel: String?,
    val createdAt: Instant?,
    val productCode: String?,
    val expiryDate: LocalDate?,
    val limitAmount: BigDecimal?,
    val effectiveDate: LocalDate?,
    val customerId: String?,
    val score: Int?,
    val riskBand: String?,
    val status: String?,
    val note: String?,
    val reasonCode: String?,
    val region: String?,
    val priority: Int?,
    val reference: String?,
)
