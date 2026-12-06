package com.ovenstead.reconciliation.core

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Adjustment(
    val id: String,
    val dueDate: LocalDate?,
    val accountId: String?,
    val score: Int?,
    val currency: String?,
    val reasonCode: String?,
    val externalId: String?,
    val status: String?,
    val region: String?,
    val feeAmount: BigDecimal?,
    val attempts: Int?,
    val customerId: String?,
    val updatedAt: Instant?,
    val ratePercent: BigDecimal?,
    val amount: BigDecimal?,
    val riskBand: String?,
    val effectiveDate: LocalDate?,
    val approvedBy: String?,
    val branchCode: String?,
    val reference: String?,
    val channel: String?,
    val expiryDate: LocalDate?,
    val productCode: String?,
    val limitAmount: BigDecimal?,
    val createdAt: Instant?,
    val active: Boolean?,
    val priority: Int?,
    val term: Int?,
    val note: String?,
)
