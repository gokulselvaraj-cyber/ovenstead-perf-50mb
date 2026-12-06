package com.ovenstead.reconciliation.admin

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class ReconBreak(
    val id: String,
    val currency: String?,
    val active: Boolean?,
    val dueDate: LocalDate?,
    val reference: String?,
    val feeAmount: BigDecimal?,
    val customerId: String?,
    val note: String?,
    val productCode: String?,
    val amount: BigDecimal?,
    val region: String?,
    val approvedBy: String?,
    val expiryDate: LocalDate?,
    val status: String?,
    val riskBand: String?,
    val branchCode: String?,
    val externalId: String?,
    val effectiveDate: LocalDate?,
    val limitAmount: BigDecimal?,
    val ratePercent: BigDecimal?,
    val channel: String?,
    val score: Int?,
    val reasonCode: String?,
    val accountId: String?,
    val updatedAt: Instant?,
    val createdAt: Instant?,
    val attempts: Int?,
    val term: Int?,
    val priority: Int?,
)
