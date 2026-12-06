package com.ovenstead.pricing.sync2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Bundle(
    val id: String,
    val region: String?,
    val channel: String?,
    val externalId: String?,
    val status: String?,
    val accountId: String?,
    val productCode: String?,
    val priority: Int?,
    val customerId: String?,
    val ratePercent: BigDecimal?,
    val currency: String?,
    val branchCode: String?,
    val approvedBy: String?,
    val limitAmount: BigDecimal?,
    val active: Boolean?,
    val reference: String?,
    val riskBand: String?,
    val term: Int?,
    val effectiveDate: LocalDate?,
    val note: String?,
    val reasonCode: String?,
    val score: Int?,
    val amount: BigDecimal?,
    val dueDate: LocalDate?,
    val feeAmount: BigDecimal?,
    val attempts: Int?,
    val updatedAt: Instant?,
    val expiryDate: LocalDate?,
    val createdAt: Instant?,
)
