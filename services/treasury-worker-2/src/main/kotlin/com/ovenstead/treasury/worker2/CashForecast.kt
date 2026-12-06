package com.ovenstead.treasury.worker2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class CashForecast(
    val id: String,
    val channel: String?,
    val reference: String?,
    val ratePercent: BigDecimal?,
    val active: Boolean?,
    val expiryDate: LocalDate?,
    val currency: String?,
    val reasonCode: String?,
    val branchCode: String?,
    val attempts: Int?,
    val dueDate: LocalDate?,
    val createdAt: Instant?,
    val limitAmount: BigDecimal?,
    val region: String?,
    val effectiveDate: LocalDate?,
    val score: Int?,
    val externalId: String?,
    val updatedAt: Instant?,
    val feeAmount: BigDecimal?,
    val priority: Int?,
    val riskBand: String?,
    val note: String?,
    val amount: BigDecimal?,
    val approvedBy: String?,
    val customerId: String?,
    val accountId: String?,
    val productCode: String?,
    val status: String?,
    val term: Int?,
)
