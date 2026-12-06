package com.ovenstead.pricing.api2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Bundle(
    val id: String,
    val expiryDate: LocalDate?,
    val riskBand: String?,
    val score: Int?,
    val status: String?,
    val accountId: String?,
    val feeAmount: BigDecimal?,
    val createdAt: Instant?,
    val branchCode: String?,
    val productCode: String?,
    val active: Boolean?,
    val dueDate: LocalDate?,
    val amount: BigDecimal?,
    val effectiveDate: LocalDate?,
    val reasonCode: String?,
    val updatedAt: Instant?,
    val priority: Int?,
    val term: Int?,
    val channel: String?,
    val ratePercent: BigDecimal?,
    val approvedBy: String?,
    val region: String?,
    val limitAmount: BigDecimal?,
    val currency: String?,
    val reference: String?,
    val externalId: String?,
    val attempts: Int?,
    val customerId: String?,
    val note: String?,
)
