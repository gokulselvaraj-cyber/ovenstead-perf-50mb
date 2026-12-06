package com.ovenstead.treasury.worker2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class LiquidityPosition(
    val id: String,
    val ratePercent: BigDecimal?,
    val customerId: String?,
    val productCode: String?,
    val amount: BigDecimal?,
    val limitAmount: BigDecimal?,
    val accountId: String?,
    val branchCode: String?,
    val feeAmount: BigDecimal?,
    val reasonCode: String?,
    val currency: String?,
    val updatedAt: Instant?,
    val dueDate: LocalDate?,
    val externalId: String?,
    val createdAt: Instant?,
    val expiryDate: LocalDate?,
    val status: String?,
    val active: Boolean?,
    val note: String?,
    val approvedBy: String?,
    val score: Int?,
    val attempts: Int?,
    val reference: String?,
    val region: String?,
    val riskBand: String?,
    val priority: Int?,
    val term: Int?,
    val effectiveDate: LocalDate?,
    val channel: String?,
)
