package com.ovenstead.pricing.api

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Tariff(
    val id: String,
    val dueDate: LocalDate?,
    val term: Int?,
    val active: Boolean?,
    val effectiveDate: LocalDate?,
    val productCode: String?,
    val ratePercent: BigDecimal?,
    val accountId: String?,
    val riskBand: String?,
    val updatedAt: Instant?,
    val approvedBy: String?,
    val channel: String?,
    val reference: String?,
    val currency: String?,
    val score: Int?,
    val note: String?,
    val reasonCode: String?,
    val region: String?,
    val externalId: String?,
    val priority: Int?,
    val status: String?,
    val expiryDate: LocalDate?,
    val createdAt: Instant?,
    val branchCode: String?,
    val amount: BigDecimal?,
    val feeAmount: BigDecimal?,
    val attempts: Int?,
    val limitAmount: BigDecimal?,
    val customerId: String?,
)
