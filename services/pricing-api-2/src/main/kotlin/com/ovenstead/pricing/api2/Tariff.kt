package com.ovenstead.pricing.api2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Tariff(
    val id: String,
    val externalId: String?,
    val term: Int?,
    val reasonCode: String?,
    val channel: String?,
    val attempts: Int?,
    val riskBand: String?,
    val currency: String?,
    val productCode: String?,
    val dueDate: LocalDate?,
    val accountId: String?,
    val updatedAt: Instant?,
    val status: String?,
    val limitAmount: BigDecimal?,
    val note: String?,
    val amount: BigDecimal?,
    val customerId: String?,
    val priority: Int?,
    val branchCode: String?,
    val ratePercent: BigDecimal?,
    val score: Int?,
    val region: String?,
    val expiryDate: LocalDate?,
    val feeAmount: BigDecimal?,
    val approvedBy: String?,
    val active: Boolean?,
    val createdAt: Instant?,
    val effectiveDate: LocalDate?,
    val reference: String?,
)
