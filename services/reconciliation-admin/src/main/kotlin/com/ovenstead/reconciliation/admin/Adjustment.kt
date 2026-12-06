package com.ovenstead.reconciliation.admin

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class Adjustment(
    val id: String,
    val branchCode: String?,
    val reasonCode: String?,
    val attempts: Int?,
    val reference: String?,
    val channel: String?,
    val productCode: String?,
    val note: String?,
    val amount: BigDecimal?,
    val expiryDate: LocalDate?,
    val status: String?,
    val externalId: String?,
    val term: Int?,
    val currency: String?,
    val score: Int?,
    val customerId: String?,
    val feeAmount: BigDecimal?,
    val active: Boolean?,
    val effectiveDate: LocalDate?,
    val region: String?,
    val riskBand: String?,
    val updatedAt: Instant?,
    val limitAmount: BigDecimal?,
    val accountId: String?,
    val ratePercent: BigDecimal?,
    val priority: Int?,
    val dueDate: LocalDate?,
    val createdAt: Instant?,
    val approvedBy: String?,
)
