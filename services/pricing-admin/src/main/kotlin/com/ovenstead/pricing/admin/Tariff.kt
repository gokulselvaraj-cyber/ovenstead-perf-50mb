package com.ovenstead.pricing.admin

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Tariff(
    val id: String,
    val createdAt: Instant?,
    val accountId: String?,
    val limitAmount: BigDecimal?,
    val riskBand: String?,
    val dueDate: LocalDate?,
    val reasonCode: String?,
    val approvedBy: String?,
    val reference: String?,
    val customerId: String?,
    val active: Boolean?,
    val expiryDate: LocalDate?,
    val ratePercent: BigDecimal?,
    val effectiveDate: LocalDate?,
    val branchCode: String?,
    val region: String?,
    val attempts: Int?,
    val score: Int?,
    val amount: BigDecimal?,
    val currency: String?,
    val priority: Int?,
    val note: String?,
    val productCode: String?,
    val externalId: String?,
    val status: String?,
    val updatedAt: Instant?,
    val term: Int?,
    val feeAmount: BigDecimal?,
    val channel: String?,
)
