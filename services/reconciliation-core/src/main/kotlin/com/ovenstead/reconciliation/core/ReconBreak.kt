package com.ovenstead.reconciliation.core

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class ReconBreak(
    val id: String,
    val effectiveDate: LocalDate?,
    val score: Int?,
    val productCode: String?,
    val updatedAt: Instant?,
    val amount: BigDecimal?,
    val dueDate: LocalDate?,
    val priority: Int?,
    val currency: String?,
    val active: Boolean?,
    val status: String?,
    val accountId: String?,
    val channel: String?,
    val reasonCode: String?,
    val ratePercent: BigDecimal?,
    val createdAt: Instant?,
    val reference: String?,
    val externalId: String?,
    val customerId: String?,
    val approvedBy: String?,
    val attempts: Int?,
    val limitAmount: BigDecimal?,
    val note: String?,
    val term: Int?,
    val riskBand: String?,
    val feeAmount: BigDecimal?,
    val expiryDate: LocalDate?,
    val branchCode: String?,
    val region: String?,
)
