package com.ovenstead.treasury.worker2

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Placement(
    val id: String,
    val status: String?,
    val expiryDate: LocalDate?,
    val riskBand: String?,
    val productCode: String?,
    val term: Int?,
    val branchCode: String?,
    val region: String?,
    val updatedAt: Instant?,
    val reasonCode: String?,
    val dueDate: LocalDate?,
    val createdAt: Instant?,
    val feeAmount: BigDecimal?,
    val currency: String?,
    val ratePercent: BigDecimal?,
    val score: Int?,
    val amount: BigDecimal?,
    val accountId: String?,
    val attempts: Int?,
    val approvedBy: String?,
    val channel: String?,
    val externalId: String?,
    val limitAmount: BigDecimal?,
    val note: String?,
    val active: Boolean?,
    val customerId: String?,
    val priority: Int?,
    val reference: String?,
    val effectiveDate: LocalDate?,
)
