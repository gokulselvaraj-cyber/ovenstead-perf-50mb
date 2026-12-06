package com.ovenstead.reconciliation.admin

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class MatchGroup(
    val id: String,
    val customerId: String?,
    val expiryDate: LocalDate?,
    val feeAmount: BigDecimal?,
    val note: String?,
    val currency: String?,
    val ratePercent: BigDecimal?,
    val dueDate: LocalDate?,
    val status: String?,
    val limitAmount: BigDecimal?,
    val channel: String?,
    val createdAt: Instant?,
    val reference: String?,
    val riskBand: String?,
    val score: Int?,
    val accountId: String?,
    val effectiveDate: LocalDate?,
    val branchCode: String?,
    val amount: BigDecimal?,
    val productCode: String?,
    val term: Int?,
    val updatedAt: Instant?,
    val active: Boolean?,
    val attempts: Int?,
    val externalId: String?,
    val region: String?,
    val approvedBy: String?,
    val reasonCode: String?,
    val priority: Int?,
)
