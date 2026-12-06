package com.ovenstead.branch.insights

import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

data class CashDrawer(
    val id: String,
    val active: Boolean?,
    val reference: String?,
    val note: String?,
    val productCode: String?,
    val accountId: String?,
    val priority: Int?,
    val channel: String?,
    val externalId: String?,
    val effectiveDate: LocalDate?,
    val approvedBy: String?,
    val ratePercent: BigDecimal?,
    val status: String?,
    val region: String?,
    val currency: String?,
    val score: Int?,
    val expiryDate: LocalDate?,
    val attempts: Int?,
    val dueDate: LocalDate?,
    val feeAmount: BigDecimal?,
    val reasonCode: String?,
    val branchCode: String?,
    val createdAt: Instant?,
    val amount: BigDecimal?,
    val customerId: String?,
    val riskBand: String?,
    val limitAmount: BigDecimal?,
    val updatedAt: Instant?,
    val term: Int?,
)
